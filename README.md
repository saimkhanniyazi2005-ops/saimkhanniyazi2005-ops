![Saim Khan — Computer Engineering, Wardha, India. Four project routes](./assets/project-routes.svg)

<p align="center">
  <b>Final-year Computer Engineering student · Bajaj Institute of Technology, Wardha · Class of 2027</b><br/>
  I build Java backends, document search tools and web apps for students.<br/>
  <b>Open to internships and entry-level software engineering roles.</b>
</p>

<p align="center">
  <a href="mailto:saimkhanniyazi2005@gmail.com?subject=Software%20development%20opportunity"><b>Email me</b></a> &nbsp; · &nbsp;
  <a href="#projects">Projects</a> &nbsp; · &nbsp;
  <a href="#java-lab">Java lab</a> &nbsp; · &nbsp;
  <a href="#leetcode-practice">LeetCode</a> &nbsp; · &nbsp;
  <a href="#github-activity">Activity</a>
</p>

## Projects

### [TaskFlow](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App) · Personal task manager

I built TaskFlow to plan assignments around study sessions. It flags overdue tasks, runs a 25-minute focus timer and saves my lists in the browser.

[![TaskFlow desktop dashboard with priority filters and task lists](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/main/screenshots/taskflow-desktop.png)](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App)

**What happens if you delete two tasks in a row?** One of my Playwright tests clicks the first Undo button and checks that only the first task returns. It then restores the second task separately.

[Source code](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App) · [Mobile preview](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/screenshots/taskflow-mobile.png) · [All 7 Playwright tests](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/tests/todo.spec.js)

### A day on campus, in four projects

| [![DocuMind-AI · Search college handbooks](./assets/campus-1.svg)](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI) | [![CampusConnect · Manage student records](./assets/campus-2.svg)](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) |
| :---: | :---: |
| [Explore text chunking tests ↗](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI/blob/main/tests/test_chunker.py) | [Inspect the MCP server ↗](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system/blob/main/mcp-server/index.js) |
| [![Dragon of North · Manage sign-ins across devices](./assets/campus-3.svg)](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) | [![CloudSage-AI · Deploy a serverless task app](./assets/campus-4.svg)](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI) |
| [Read the k6 load test ↗](https://github.com/saimkhanniyazi2005-ops/dragon-of-north/blob/master/load_tests/auth-load-test.js) | [View Terraform resources ↗](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI/blob/main/terraform/main.tf) |

<details>
<summary><b>01 &nbsp; 09:00 &nbsp; “Am I eligible for this placement drive?”</b></summary>

### [DocuMind-AI](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI) · Document search

The answer might be buried in a PDF. DocuMind splits documents into passages and uses FastEmbed to represent their meaning as vectors. Qdrant finds passages relevant to the question, and a language model uses them to draft a reply.

**Test idea** · Can the assistant find a rule about “academic arrears” when a student asks about “backlogs”?

`Python` `Streamlit` `FastEmbed` `Qdrant`

</details>

<details>
<summary><b>02 &nbsp; 11:30 &nbsp; “Can I update a student record from two different tools?”</b></summary>

### [CampusConnect](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) · Student management

A React dashboard and an MCP server give users two ways to work with student records. Both use the same Express API, so the backend can apply the same validation rules to both.

**Test idea** · Update a record through an MCP tool, then open the dashboard and check that it shows the same change.

`React` `Node.js` `Express` `MongoDB` `MCP`

</details>

<details>
<summary><b>03 &nbsp; 14:00 &nbsp; “Which of my devices are still signed in?”</b></summary>

### [Dragon of North](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) · Authentication

A login is only the start of a session. This project tracks sessions by device and rotates refresh tokens so a user can stay signed in as short-lived access tokens expire.

**Test idea** · Sign out on one device and check whether the other device can still access the account.

`Java` `Spring Boot` `JWT`

</details>

<details>
<summary><b>04 &nbsp; 17:30 &nbsp; “Where does tomorrow’s task list live?”</b></summary>

### [CloudSage-AI](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI) · Infrastructure as code

A Cloudflare Worker serves the task app and its API. Workers KV stores the tasks. Terraform describes how the two connect so the deployment can be reproduced from version-controlled files.

**Test idea** · Redeploy the Worker and check that yesterday’s tasks are still there.

`Terraform` `Cloudflare Workers` `Workers KV` `GitHub Actions`

</details>

<details>
<summary><b>Interface gallery</b> · CampusConnect and Dragon of North</summary>

| [CampusConnect](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) | [Dragon of North](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) |
| :--- | :--- |
| [![CampusConnect dashboard in dark mode](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/three-tier-student-management-system/main/docs/screenshots/desktop-dark.png)](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) | [![Dragon of North account creation screen](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/dragon-of-north/master/images/img.png)](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) |
| Student records · React and Express | Account security · Java and Spring Boot |

</details>

## Tools I use

| Area | Technologies |
| --- | --- |
| Backend | Java, Spring Boot, Node.js, Express |
| Frontend | JavaScript, React, HTML, CSS |
| Data and search | Python, PostgreSQL, MongoDB, Qdrant, FastEmbed |
| Testing and deployment | Playwright, GitHub Actions, Terraform, Cloudflare Workers |

## Java lab

<details>
<summary><b>Why does XIV equal 14?</b> Walk through the Java code</summary>

[![Read XIV from right to left. V adds 5, I subtracts 1 and X adds 10, giving 14.](./assets/roman-trace.svg)](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java)

The **I** comes before a larger symbol, **V**, so it takes one away. The **X** comes before a smaller symbol, **I**, so it adds ten.

[**Read the Java code**](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java) · [Download RomanTrace.java](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/main/examples/RomanTrace.java)

With JDK 17 or newer, open a terminal in the folder containing the downloaded file. No build tools are needed.

```sh
java RomanTrace.java XIV
java RomanTrace.java 2026
java RomanTrace.java --test
```

The first command prints a running total. The second gives `MMXXVI`. The test converts every integer from 1 through 3,999 to Roman numerals and back, checks two reference examples and rejects six invalid inputs.

</details>

### Two Sum · One problem, two approaches

In [Two Sum](https://leetcode.com/problems/two-sum/), given `[3, 2, 4]` and a target of `6`, which two indices would you return?

<details>
<summary>Reveal the answer and the trade-off</summary>

**`[1, 2]`** because the values at those indices are 2 and 4. The first 3 needs another 3 at a different index.

| Approach | Time | Extra space |
| --- | --- | --- |
| Check every pair with two loops | O(n²) | O(1) |
| Look up the missing value in a hash map before storing the current index | O(n) on average | O(n) |

</details>

## LeetCode practice

[![LeetCode progress for KbOKLrWMhC by difficulty](./assets/leetcode.svg)](https://leetcode.com/u/KbOKLrWMhC/)

<sub>[LeetCode profile](https://leetcode.com/u/KbOKLrWMhC/) · [Checks for updates every 30 minutes](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/actions/workflows/leetcode.yml)</sub>

## GitHub activity

[![GitHub activity, animated contribution calendar and 3D skyline](./assets/activity.svg)](https://github.com/saimkhanniyazi2005-ops?tab=overview)

<sub>Updated daily from GitHub · [View the workflow](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/actions/workflows/activity.yml)</sub>

---

<p align="center">
  <b>Have an internship or junior developer role in mind?</b><br/>
  <a href="mailto:saimkhanniyazi2005@gmail.com?subject=Software%20development%20opportunity">saimkhanniyazi2005@gmail.com</a> &nbsp; · &nbsp;
  <a href="https://github.com/saimkhanniyazi2005-ops?tab=repositories">All repositories</a>
</p>
