
// Selected difficulty
let selectedDifficulty = "Medium";

// Store generated questions and answers
let generatedQuestions = [];
let userAnswers = [];
let currentQuestion = 0;

// Difficulty buttons
const difficultyButtons = document.querySelectorAll(".difficulty");

difficultyButtons.forEach(button => {
    button.addEventListener("click", function () {
        difficultyButtons.forEach(item => {
            item.classList.remove("active");
        });

        this.classList.add("active");
        selectedDifficulty = this.dataset.level;
    });
});

// Upload TXT file
const fileUpload = document.getElementById("fileUpload");
const learningMaterial = document.getElementById("learningMaterial");

fileUpload.addEventListener("change", function () {
    const file = this.files[0];

    if (!file) return;

    if (!file.name.toLowerCase().endsWith(".txt")) {
        alert("Please select a TXT file.");
        this.value = "";
        return;
    }

    const reader = new FileReader();

    reader.onload = function (event) {
        learningMaterial.value = event.target.result;
        alert("Learning material uploaded successfully!");
    };

    reader.onerror = function () {
        alert("Unable to read the selected file.");
    };

    reader.readAsText(file);
});

// Generate quiz button
const generateButton = document.getElementById("generateButton");

generateButton.addEventListener("click", async function () {

    const material = learningMaterial.value.trim();
    const subject = document.getElementById("subject").value;
    const questionCount = Number(
        document.getElementById("questionCount").value
    );

    if (material.length === 0) {
        alert("Please enter or upload your learning materials.");
        return;
    }

    if (!Number.isInteger(questionCount) ||
        questionCount < 1 || questionCount > 20) {
        alert("Please enter between 1 and 20 questions.");
        return;
    }

    const quizStatus = document.getElementById("quizStatus");
    const quizContent = document.getElementById("quizContent");

    try {
        generateButton.disabled = true;
        generateButton.textContent = "Generating...";

        quizStatus.textContent = "Connecting to ILMU AI...";
        quizContent.textContent = "Please wait while your questions are generated.";

        // Send information to Java backend
        const response = await fetch("/api/generate", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                subject: subject,
                difficulty: selectedDifficulty,
                material: material,
                numberOfQuestions: questionCount
            })
        });

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.error || "Unable to generate quiz.");
        }

        if (!Array.isArray(data.questions) ||
            data.questions.length === 0) {
            throw new Error("No questions were returned.");
        }

        generatedQuestions = data.questions;
        userAnswers = new Array(generatedQuestions.length).fill(null);
        currentQuestion = 0;

        quizStatus.textContent =
            generatedQuestions.length + " questions generated successfully!";

        displayQuestion();

    } catch (error) {
        quizStatus.textContent = "Quiz generation failed.";
        quizContent.textContent = error.message;

    } finally {
        generateButton.disabled = false;
        generateButton.textContent = "✨ Generate Quiz";
    }
});

// Display one question
function displayQuestion() {

    const quizContent = document.getElementById("quizContent");

    quizContent.replaceChildren();
    // Create quiz progress bar
    const progressContainer = document.createElement("div");
    progressContainer.className = "progress-container";

    const progressBar = document.createElement("div");
    progressBar.className = "progress-bar";

    const progress =
    ((currentQuestion + 1) / generatedQuestions.length) * 100;

    progressBar.style.width = progress + "%";

    progressContainer.appendChild(progressBar);
    quizContent.appendChild(progressContainer);

    const question = generatedQuestions[currentQuestion];

    const questionTitle = document.createElement("h2");
    questionTitle.textContent =
        "Question " + (currentQuestion + 1) + " of " +
        generatedQuestions.length;

    const questionText = document.createElement("p");
    questionText.textContent = question.question;

    quizContent.appendChild(questionTitle);
    quizContent.appendChild(questionText);

    question.options.forEach((option, index) => {

        const label = document.createElement("label");
        const radio = document.createElement("input");

        radio.type = "radio";
        radio.name = "answer";
        radio.value = index;
        radio.checked = userAnswers[currentQuestion] === index;

        radio.addEventListener("change", function () {
            userAnswers[currentQuestion] = index;
        });

        label.appendChild(radio);
        label.appendChild(
            document.createTextNode(" " + option)
        );

        quizContent.appendChild(label);
        quizContent.appendChild(document.createElement("br"));
    });

    // Navigation buttons
    const navigation = document.createElement("div");

    const previousButton = document.createElement("button");
    previousButton.textContent = "Previous";
    previousButton.disabled = currentQuestion === 0;

    previousButton.addEventListener("click", function () {
        currentQuestion--;
        displayQuestion();
    });

    const nextButton = document.createElement("button");

    if (currentQuestion === generatedQuestions.length - 1) {
        nextButton.textContent = "Submit Quiz";
    } else {
        nextButton.textContent = "Next";
    }

    nextButton.addEventListener("click", function () {

        if (currentQuestion === generatedQuestions.length - 1) {
            submitQuiz();
        } else {
            currentQuestion++;
            displayQuestion();
        }
    });

    navigation.appendChild(previousButton);
    navigation.appendChild(nextButton);

    quizContent.appendChild(navigation);
}

// Calculate quiz result
function submitQuiz() {

    let score = 0;

    generatedQuestions.forEach((question, index) => {
        if (userAnswers[index] === question.correctAnswer) {
            score++;
        }
    });

    const percentage = Math.round(
        (score / generatedQuestions.length) * 100
    );

    const quizStatus = document.getElementById("quizStatus");
    const quizContent = document.getElementById("quizContent");

    quizStatus.textContent = "Quiz completed!";

    quizContent.replaceChildren();

    const resultTitle = document.createElement("h2");
    resultTitle.textContent = "Your Quiz Results";

    const resultScore = document.createElement("h3");
    resultScore.textContent =
        score + " / " + generatedQuestions.length;

    const resultPercentage = document.createElement("p");
    resultPercentage.textContent =
        "Your score: " + percentage + "%";

    quizContent.appendChild(resultTitle);
    quizContent.appendChild(resultScore);
    quizContent.appendChild(resultPercentage);

    // Review answers
    generatedQuestions.forEach((question, index) => {

        const review = document.createElement("div");

        if (userAnswers[index] === question.correctAnswer) {
            review.className = "review-correct";
        } else if (userAnswers[index] === null) {
            review.className = "review-unanswered";
        } else {
            review.className = "review-incorrect";
        }

        const title = document.createElement("h3");
        title.textContent =
            "Question " + (index + 1) + ": " + question.question;

        const userAnswer = document.createElement("p");

        if (userAnswers[index] === null) {
            userAnswer.textContent = "Your answer: Not answered";
        } else {
            userAnswer.textContent =
                "Your answer: " +
                question.options[userAnswers[index]];
        }

        const correctAnswer = document.createElement("p");
        correctAnswer.textContent =
            "Correct answer: " +
            question.options[question.correctAnswer];

        review.appendChild(title);
        review.appendChild(userAnswer);
        review.appendChild(correctAnswer);

        if (userAnswers[index] !== question.correctAnswer) {
            const explanation = document.createElement("p");
            explanation.textContent =
                "Explanation: " + question.explanation;

            review.appendChild(explanation);
        }

        quizContent.appendChild(review);
    });
}
