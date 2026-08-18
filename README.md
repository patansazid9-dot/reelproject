# The Algorithm Knows You Too Well 🧠⚡

> An AI-powered recommendation agent that analyzes short-form video interactions (Reels/Shorts), infers latent technology and career interests from content + behavior, filters out clickbait/hype, and recommends high-value engineering content.

---

## 🌟 Key Features

1. **Latent Interest Inference Engine (No Shallow Keyword Matching)**:
   - Evaluates multi-reel interactions.
   - Example: Watching a *Java NullPointer meme* + *Software Engineer Day-in-the-Life* + *Coding Interview Joke* + *Laptop Comparison* infers an overarching **Software Engineering / Technology** interest, rather than simply recommending more Java memes.
2. **Behavioral Weighting System**:
   - Incorporates watch percentage, likes, saves, replays, and immediate skips.
   - Configurable formula weights for completion, saves, replays, and skip penalties.
3. **Anti-Hype & Content Quality Filter ("Why Not This?")**:
   - Detects exaggerated career claims (*"10 AI tools that will get you a job in 24 hours"*).
   - Penalizes clickbait items and exposes explicit rejection rationales in a dedicated panel.
4. **Dual Execution Engine (AI Mode & Demo Intelligence Fallback)**:
   - **AI Mode**: Calls OpenAI-compatible LLM endpoints for reasoning.
   - **Demo Intelligence Mode**: Full-featured deterministic fallback engine running without requiring API keys.
5. **3-Minute Hackathon Live Demo Stepper**:
   - Built-in guided stepper driving judges through the "Java Trap" to the "Anti-Hype Rejection" wow moments.
6. **Dynamic Algorithm Configurator**:
   - Real-time sliders allowing judges to tweak behavioral weights and anti-hype penalties live.

---

## 📐 Architecture Diagram

```mermaid
graph TD
    A[Student Short-Form Video Interactions] --> B[Behavioral Weighting Engine]
    A --> C[Content & Caption Parser]
    B --> D[Semantic Clustering & Latent Inference]
    C --> D
    D --> E{AI Provider Available?}
    E -- Yes --> F[OpenAI-Compatible LLM Inference]
    E -- No --> G[Demo Intelligence Scoring Fallback]
    F --> H[Candidate Recommendation Scoring]
    G --> H
    H --> I[Anti-Hype & Quality Filter]
    I -- High Hype / Low Quality --> J["Why Not This?" Rejected List]
    I -- High Educational Value --> K[Top Recommended Tech Reel]
    K --> L[Interactive Dark Dashboard]
```

---

## 🧪 Recommendation Scoring Formula

$$\text{Score} = (\text{Match} \times 0.30) + (\text{Semantic} \times 0.20) + (\text{LearningValue} \times 0.20) + (\text{Career} \times 0.10) + (\text{Engagement} \times 0.10) + (\text{Quality} \times 0.10) - \text{HypePenalty} - \text{RepetitionPenalty}$$

All weights can be dynamically tuned in the frontend drawer or via `POST /api/config`.

---

## 🚀 Quick Start Guide

### Prerequisites
- Python 3.10+
- Node.js 18+ & npm

### 1. Backend Setup
```bash
cd backend
python -m venv venv
# On Windows:
venv\Scripts\activate
# On Linux/macOS:
source venv/bin/activate

pip install fastapi uvicorn pydantic pydantic-settings httpx pytest pytest-asyncio
uvicorn app.main:app --reload --port 8000
```
Backend API will be running at `http://localhost:8000` (Swagger UI at `http://localhost:8000/docs`).

### 2. Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Frontend Web App will be running at `http://localhost:3000`.

---

## 🧪 Running Automated Tests

The test suite validates all 5 prompt requirement scenarios:
1. **Java Trap**: Deduces Software Engineering umbrella interest instead of keyword Java.
2. **AI Hype**: Flagging and penalizing clickbait 24hr job claim reels.
3. **DSA Grind**: Data structures and algorithms inference.
4. **Hardware**: Developer setups and hardware interest.
5. **Mixed Interests**: Multi-domain tech umbrella.

Run tests:
```bash
cd backend
pytest tests/test_recommendations.py
```

---

## 🎬 3-Minute Live Hackathon Demo Walkthrough

1. **Step 1**: Click **Scenario 1: Java Trap** preset. Observe the student's raw interaction history (Java meme, lifestyle reel, interview joke, laptop video).
2. **Step 2**: Click **Run AI Analysis**. Watch the animated pipeline sequence.
3. **Step 3**: DEDUCE Interest. Point to the **Student Interest Profile**:
   > *"The AI discovered the student isn't just looking for Java memes; they are developing a broad Software Engineering interest!"*
4. **Step 4**: Highlight Top Recommendation: **"How HashMaps Work Under the Hood"** (DSA / CS depth).
5. **Step 5**: Switch to **Scenario 2: AI Hype Filter** & click **"Why Not This?"** tab:
   > *"Notice how the system rejected '10 AI Tools That Will Get You a Job' because its hype score is 92% and educational value is 20%."*

---

## 📄 License
MIT License.
