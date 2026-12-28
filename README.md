![Saim Khan · Java and backend development · Computer Engineering, Class of 2027 · Wardha, India](./assets/backend-header.svg)

I’m a final-year Computer Engineering student at **Bajaj Institute of Technology, Wardha**. I build APIs with Java and Spring Boot. I’m especially interested in how applications handle sign-ins across devices and how to test that behavior.

**Open to software engineering internships and entry-level roles.**

[Email me](mailto:saimkhanniyazi2005@gmail.com) &nbsp; · &nbsp; [All repositories](https://github.com/saimkhanniyazi2005-ops?tab=repositories) &nbsp; · &nbsp; [Java practice](#java-practice) &nbsp; · &nbsp; [LeetCode](https://leetcode.com/u/KbOKLrWMhC/)

## Selected projects

### [Dragon of North](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) · Authentication and session management

A user signs out on a shared computer. Should their phone stay signed in? I built device-specific sessions so users can revoke one session while keeping the others active. The backend rotates refresh tokens and uses Redis to limit repeated login attempts.

[Explore the backend](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) &nbsp; · &nbsp; [Read the k6 login load test](https://github.com/saimkhanniyazi2005-ops/dragon-of-north/blob/master/load_tests/auth-load-test.js)

### [TaskFlow](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App) · Personal task manager

I built TaskFlow to plan assignments around study sessions. It saves tasks in the browser, flags missed deadlines and includes a 25-minute focus timer.

[![TaskFlow dashboard showing tasks, priorities and lists](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/main/screenshots/taskflow-desktop.png)](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App)

**An edge case I tested** — Delete two tasks, then click the first Undo button. Only the first task should return. One of the seven Playwright tests checks both tasks independently.

[View JavaScript](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/script.js) &nbsp; · &nbsp; [Read the Playwright tests](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/tests/todo.spec.js) &nbsp; · &nbsp; [Mobile preview](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/screenshots/taskflow-mobile.png)

### More projects

| Project | What I built | Code sample |
| --- | --- | --- |
| [DocuMind-AI](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI) | A Python app that finds relevant passages in college handbooks using FastEmbed and Qdrant. | [Text chunking tests](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI/blob/main/tests/test_chunker.py) |
| [CampusConnect](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) | A React dashboard and an MCP server that share one Express API for student records. | [MCP server](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system/blob/main/mcp-server/index.js) |
| [CloudSage-AI](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI) | A student task app running on Cloudflare Workers with persistent storage in Workers KV. | [Terraform configuration](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI/blob/main/terraform/main.tf) |

## Technical skills

- **Backend** &nbsp; Java, Spring Boot, Node.js, Express
- **Web** &nbsp; JavaScript, React, HTML, CSS
- **Data and search** &nbsp; Python, PostgreSQL, MongoDB, Redis, Qdrant
- **Testing and deployment** &nbsp; Playwright, k6, GitHub Actions, Terraform

## Java practice

[**RomanTrace.java**](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java) shows how a Roman numeral becomes an integer, one character at a time. Its self-test checks all 3,999 integers from 1 through 3,999 by converting each to a Roman numeral and back.

<details>
<summary>Walk through XIV and run the Java example</summary>

[![Reading XIV from right to left gives 5, then 4, then 14](./assets/roman-trace.svg)](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java)

Run these commands with JDK 17 or newer from the folder containing [RomanTrace.java](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/main/examples/RomanTrace.java).

```sh
java RomanTrace.java XIV
java RomanTrace.java --test
```

</details>

<details>
<summary>LeetCode progress and GitHub activity</summary>

[![LeetCode progress by difficulty](./assets/leetcode.svg)](https://leetcode.com/u/KbOKLrWMhC/)

[![GitHub contribution calendar](./assets/activity.svg)](https://github.com/saimkhanniyazi2005-ops?tab=overview)

</details>

---

**Get in touch** &nbsp; [saimkhanniyazi2005@gmail.com](mailto:saimkhanniyazi2005@gmail.com) &nbsp; · &nbsp; Wardha, Maharashtra, India
