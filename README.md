# VerseGuide WhatsApp Bot

**VerseGuide** is a WhatsApp bot that helps people find Bible verses and reflections tailored to their emotions or spiritual needs. Users simply send a message describing how they feel or what they're going through (e.g., "anxiety", "hope", "forgiveness"), and the bot responds with a relevant Bible verse and an encouraging reflection.

Built with Spring Boot, Twilio WhatsApp API, and Spring AI (OpenAI), VerseGuide provides compassionate spiritual guidance through an intuitive conversational interface.

---

## Table of Contents

- [Features](#features)
- [Why VerseGuide](#why-verseguide)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Configuration](#configuration)
  - [Running Locally](#running-locally)
  - [Testing the Bot](#testing-the-bot)
- [Usage](#usage)
- [Rate Limiting](#rate-limiting)
- [Project Structure](#project-structure)
- [Deployment](#deployment)
- [Contributing](#contributing)
- [License](#license)

---

## Features

- **AI-Powered Verse Selection**: Uses OpenAI GPT models via Spring AI to generate contextually relevant Bible verses and reflections
- **WhatsApp Integration**: Seamless messaging experience through Twilio WhatsApp API
- **Rate Limiting**: Daily usage limits (default: 5 requests per day) to manage API costs
- **Status Command**: Users can check their remaining daily requests by sending "status"
- **Compassionate Responses**: Uses carefully crafted prompts to provide warm, empathetic spiritual guidance
- **Webhook-Based**: Receives and processes messages through Twilio webhooks
- **Production-Ready**: Includes Spring Boot Actuator for monitoring and health checks

---

## Why VerseGuide

Many people turn to scripture for comfort, guidance, or inspiration during difficult times, but finding the *right* verse at the *right* moment can be challenging. VerseGuide bridges that gap by allowing users to express their feelings or struggles, and instantly receive a thoughtfully-chosen verse with a personal reflection that speaks directly to their situation.

From a developer perspective, this project demonstrates a clean integration of:
- WhatsApp messaging via Twilio
- AI-powered content generation with Spring AI
- RESTful webhook handling
- Rate limiting and usage tracking
- Modern Spring Boot best practices

---

## Tech Stack

- **Language**: Java 21
- **Framework**: Spring Boot 3.5.6
- **WhatsApp API**: Twilio SDK 9.0.0
- **AI Integration**: Spring AI 1.0.3 with OpenAI
- **Build Tool**: Maven
- **Monitoring**: Spring Boot Actuator
- **Utilities**: Lombok for reduced boilerplate

---

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.x
- Twilio account with WhatsApp enabled
- OpenAI API key
- ngrok or similar tool for local webhook testing (optional)

### Installation

```bash
# Clone the repository
git clone https://github.com/your-username/verseguide-whatsapp.git
cd verseguide-whatsapp

# Build the project
mvn clean package -DskipTests
```

### Configuration

Create environment variables or update `src/main/resources/application.properties`:

```properties
# Twilio WhatsApp Configuration
TWILIO_ACCOUNT_SID=your_twilio_account_sid
TWILIO_AUTH_TOKEN=your_twilio_auth_token
# Twilio sandbox number (for testing) or your production WhatsApp number
twilio.from-number=whatsapp:+14155238886

# OpenAI Configuration
OPENAI_API_KEY=your_openai_api_key

# AI Model Settings
ai.model=gpt-4.1-nano
ai.temperature=0.6
ai.max-tokens=500

# Rate Limiting
rate.limit.daily=5
```

**Important**: Never commit your API keys to version control. Use environment variables or a secrets management solution in production.

### Running Locally

```bash
# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

### Testing the Bot

1. **Set up ngrok** (for local testing):
   ```bash
   ngrok http 8080
   ```

2. **Configure Twilio Webhook**:
   - Go to your Twilio Console
   - Navigate to your WhatsApp sandbox or production number settings
   - Set the webhook URL to: `https://your-ngrok-url.ngrok.io/whatsapp/webhook`
   - Method: POST

3. **Send a message**:
   - Join your Twilio WhatsApp sandbox (if using sandbox)
   - Send a message like "I'm feeling anxious" or "hope"
   - The bot will respond with a verse and reflection

---

## Usage

### Commands

- **status**: Check your remaining daily requests
  ```
  User: status
  Bot: You have 3 requests remaining today (limit: 5)
  ```

### Getting a Verse

Simply send any message describing your emotional or spiritual need:

```
User: I need peace in anxious times
Bot: 📖 Verse: "Do not be anxious about anything, but in every situation,
by prayer and petition, with thanksgiving, present your requests to God."
- Philippians 4:6

🕊️ Reflection: This verse reminds us that we don't have to carry our
worries alone. When anxiety weighs on you, bringing your concerns to God
in prayer is a pathway to peace, knowing He cares deeply for you.
```

---

## Rate Limiting

The bot includes built-in rate limiting to manage API costs:

- **Default Limit**: 5 requests per day per user
- **Tracking**: In-memory storage using `ConcurrentHashMap`
- **Reset**: Automatically resets daily at midnight
- **Configurable**: Adjust via `rate.limit.daily` property

When limit is reached:
```
⚠️ You've reached your daily limit of 5 requests.
Please try again tomorrow!
```

---

## Project Structure

```
src/
├── main/
│   ├── java/com/chikere/verseguide/
│   │   ├── VerseguideApplication.java          # Main application entry point
│   │   ├── config/
│   │   │   ├── AiModelConfig.java             # Spring AI ChatClient configuration
│   │   │   ├── TwilioConfig.java              # Twilio SDK initialization
│   │   │   └── TwilioProperties.java          # Twilio properties binding
│   │   ├── controller/
│   │   │   ├── WhatsappWebhookController.java # Webhook endpoint for incoming messages
│   │   │   └── VerseController.java           # REST API endpoints (optional)
│   │   ├── service/
│   │   │   ├── VerseService.java              # AI verse generation logic
│   │   │   ├── WhatsAppMessageService.java    # Message handling & rate limiting
│   │   │   ├── WhatsAppSenderService.java     # Twilio message sending
│   │   │   └── RateLimiterService.java        # Daily usage tracking
│   │   ├── util/
│   │   │   ├── PromptLoader.java              # Loads AI prompt templates
│   │   │   ├── MessageSanitizer.java          # Input sanitization
│   │   │   └── TwilioWebhookParser.java       # Webhook payload parsing
│   │   └── model/
│   │       └── WhatsAppIncomingMessage.java   # Message data model
│   └── resources/
│       ├── application.properties             # Application configuration
│       └── prompts/
│           └── verse_prompt.txt               # AI prompt template
└── test/
    └── java/com/chikere/verseguide/
        └── VerseguideApplicationTests.java    # Unit tests
```

---

## Deployment

### Railway

1. Create a new project on [Railway](https://railway.app)
2. Connect your GitHub repository
3. Add environment variables:
   - `TWILIO_ACCOUNT_SID`
   - `TWILIO_AUTH_TOKEN`
   - `OPENAI_API_KEY`
4. Railway will automatically detect the Spring Boot application and deploy
5. Update your Twilio webhook URL to your Railway deployment URL

### AWS Elastic Beanstalk

```bash
# Build the JAR
mvn clean package

# Deploy using EB CLI
eb init -p java-21 verseguide-whatsapp
eb create verseguide-env
eb setenv TWILIO_ACCOUNT_SID=xxx TWILIO_AUTH_TOKEN=xxx OPENAI_API_KEY=xxx
eb deploy
```

### Docker

```dockerfile
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/verseguide-whatsapp-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
docker build -t verseguide-whatsapp .
docker run -p 8080:8080 \
  -e TWILIO_ACCOUNT_SID=xxx \
  -e TWILIO_AUTH_TOKEN=xxx \
  -e OPENAI_API_KEY=xxx \
  verseguide-whatsapp
```

---

## Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m 'Add amazing feature'`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

Please ensure your code follows existing conventions and includes appropriate tests.

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## Acknowledgements

- [Spring Boot](https://spring.io/projects/spring-boot) - Application framework
- [Spring AI](https://spring.io/projects/spring-ai) - AI integration
- [Twilio](https://www.twilio.com/) - WhatsApp messaging API
- [OpenAI](https://openai.com/) - AI language models
- The Bible - Source of wisdom and comfort

---

## Support

For issues, questions, or suggestions, please open an issue on GitHub or contact the maintainers.

**Note**: This bot is intended for spiritual encouragement and is not a substitute for professional counseling or medical advice.