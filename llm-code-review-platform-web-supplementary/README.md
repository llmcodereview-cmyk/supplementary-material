# LLM Code Review Platform Web

Frontend Angular for the LLM Code Review Platform. The application provides screens to run ContextCRBench experiments, monitor asynchronous executions, inspect metrics, browse item-level results, and view agentic tool-call traces.

## Requirements

- Node.js compatible with Angular 20
- npm
- Backend running at `http://localhost:8080`

## Backend Dependency

The frontend calls the backend API at:

```text
http://localhost:8080/api/experiments/context-crbench
```

The base URL is currently configured in:

```text
src/app/experiment-api.ts
```

Start the backend before using the experiment screens.

## Install Dependencies

```bash
npm install
```

## Development Server

```bash
npm start
```

or:

```bash
npx ng serve
```

Open:

```text
http://localhost:4200
```

The app reloads automatically when source files change.

## Build

```bash
npm run build
```

The compiled files are generated in `dist/`.

## Tests

```bash
npm test
```

## Main Areas

- Classic experiment execution
- Agentic experiment execution
- Execution progress monitoring
- Metrics dashboard
- Result listing
- Tool-call trace inspection for agentic runs

## Related Project

The Spring Boot backend is maintained separately. Clone or place it in a local directory, for example:

```text
../llm-code-review-platform
```

