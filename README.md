![Saim Khan — Computer Engineering, Wardha, India. Four project routes](./assets/project-routes.svg)

<p align="center">
  <b>Final-year Computer Engineering student at Bajaj Institute of Technology, Wardha</b><br/>
  I build Java backends and document search tools. I’m looking for internships and entry-level software roles.
</p>

<p align="center">
  <a href="mailto:saimkhanniyazi2005@gmail.com?subject=Software%20development%20opportunity"><b>Contact me</b></a> &nbsp; · &nbsp;
  <a href="https://github.com/saimkhanniyazi2005-ops?tab=repositories">Repositories</a> &nbsp; · &nbsp;
  <a href="#java-lab"><b>Try the Java lab</b></a> &nbsp; · &nbsp;
  <a href="#leetcode-practice"><b>LeetCode progress</b></a> &nbsp; · &nbsp;
  <a href="#github-activity">Activity</a>
</p>

## Featured project · [TaskFlow](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App)

I built TaskFlow to plan assignments and study sessions. I can sort tasks by priority, spot overdue work and start a 25-minute focus timer. Tasks stay in the browser’s local storage, so there’s no sign-up.

[![TaskFlow desktop dashboard with task lists and priorities](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/main/screenshots/taskflow-desktop.png)](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App)

**HTML · CSS · JavaScript · Playwright**

[View source](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App) · [See the mobile layout](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/screenshots/taskflow-mobile.png) · [Explore the 7 Playwright tests](https://github.com/saimkhanniyazi2005-ops/TaskFlow-Todo-App/blob/main/tests/todo.spec.js)

## A day on campus, in four projects

| [![DocuMind-AI · Search college handbooks](./assets/campus-1.svg)](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI) | [![CampusConnect · Manage student records](./assets/campus-2.svg)](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) |
| :---: | :---: |
| [Explore text chunking tests ↗](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI/blob/main/tests/test_chunker.py) | [Inspect the MCP server ↗](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system/blob/main/mcp-server/index.js) |
| [![Dragon of North · Manage sign-ins across devices](./assets/campus-3.svg)](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) | [![CloudSage-AI · Deploy a serverless task app](./assets/campus-4.svg)](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI) |
| [Read the k6 load test ↗](https://github.com/saimkhanniyazi2005-ops/dragon-of-north/blob/master/load_tests/auth-load-test.js) | [View Terraform resources ↗](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI/blob/main/terraform/main.tf) |

### Behind the projects

<details>
<summary><b>01 &nbsp; 09:00 &nbsp; “Am I eligible for this placement drive?”</b></summary>

### [DocuMind-AI](https://github.com/saimkhanniyazi2005-ops/DocuMind-AI) · Document search

The answer might be buried in a PDF. DocuMind splits documents into passages and uses FastEmbed to represent their meaning as vectors. Qdrant finds passages relevant to the question, and a language model uses them to draft a reply.

**What I'd test** · Can the assistant find a rule about “academic arrears” when a student asks about “backlogs”?

`Python` `Streamlit` `FastEmbed` `Qdrant`

</details>

<details>
<summary><b>02 &nbsp; 11:30 &nbsp; “Can I update a student record from two different tools?”</b></summary>

### [CampusConnect](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) · Student management

A React dashboard and an MCP server give users two ways to work with student records. Both use the same Express API, so the backend can apply the same validation rules to both.

**What I'd test** · Update a record through an MCP tool, then open the dashboard and check that it shows the same change.

`React` `Node.js` `Express` `MongoDB` `MCP`

</details>

<details>
<summary><b>03 &nbsp; 14:00 &nbsp; “Which of my devices are still signed in?”</b></summary>

### [Dragon of North](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) · Authentication

A login is only the start of a session. This project tracks sessions by device and rotates refresh tokens so a user can stay signed in as short-lived access tokens expire.

**What I'd test** · Sign out on one device and check whether the other device can still access the account.

`Java` `Spring Boot` `JWT`

</details>

<details>
<summary><b>04 &nbsp; 17:30 &nbsp; “Where does tomorrow’s task list live?”</b></summary>

### [CloudSage-AI](https://github.com/saimkhanniyazi2005-ops/CloudSage-AI) · Infrastructure as code

A Cloudflare Worker serves the task app and its API. Workers KV stores the tasks. Terraform describes how the two connect so the deployment can be reproduced from version-controlled files.

**What I'd test** · Redeploy the Worker and check that yesterday’s tasks are still there.

`Terraform` `Cloudflare Workers` `Workers KV` `GitHub Actions`

</details>

<details>
<summary><b>Interface gallery</b> · CampusConnect and Dragon of North</summary>

| [CampusConnect](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) | [Dragon of North](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) |
| :--- | :--- |
| [![CampusConnect dashboard in dark mode](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/three-tier-student-management-system/main/docs/screenshots/desktop-dark.png)](https://github.com/saimkhanniyazi2005-ops/three-tier-student-management-system) | [![Dragon of North account creation screen](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/dragon-of-north/master/images/img.png)](https://github.com/saimkhanniyazi2005-ops/dragon-of-north) |
| Student records · React and Express | Account security · Java and Spring Boot |

</details>

## Java lab

### Why does XIV equal 14?

[![Read XIV from right to left. V adds 5, I subtracts 1 and X adds 10, giving 14.](./assets/roman-trace.svg)](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java)

The **I** comes before a larger symbol, **V**, so it takes one away. The **X** comes before a smaller symbol, **I**, so it adds ten.

[**Read the Java code**](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/blob/main/examples/RomanTrace.java) · [Download RomanTrace.java](https://raw.githubusercontent.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/main/examples/RomanTrace.java)

<details>
<summary><b>Try it locally</b> · Convert a number or run the tests</summary>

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

## My developer journey

```console
$ whoami
Saim Khan • Computer Engineering • Wardha, India

$ cat learning.md
Java arrays and hash maps → Spring Boot sessions → Document search
```

<p align="center">
<img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/java/java-original.svg" alt="Java" title="Java" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/python/python-original.svg" alt="Python" title="Python" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/javascript/javascript-original.svg" alt="JavaScript" title="JavaScript" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/react/react-original.svg" alt="React" title="React" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/spring/spring-original.svg" alt="Spring" title="Spring" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/nodejs/nodejs-original.svg" alt="Node.js" title="Node.js" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/postgresql/postgresql-original.svg" alt="PostgreSQL" title="PostgreSQL" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/mongodb/mongodb-original.svg" alt="MongoDB" title="MongoDB" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/git/git-original.svg" alt="Git" title="Git" /> &nbsp; <img width="36" height="36" src="https://cdn.jsdelivr.net/gh/devicons/devicon@v2.17.0/icons/terraform/terraform-original.svg" alt="Terraform" title="Terraform" />
</p>

<details>
<summary><b>My learning roadmap</b> · What I’m practicing next</summary>

| Area | Next exercise |
| --- | --- |
| Java and DSA | Solve the same array problem with nested loops and a hash map. Compare time and memory. |
| Spring Boot | Write a test for signing out of one device while a second session stays active. |
| AI search | Compare results for “backlogs” and “academic arrears” on the same handbook. |

</details>

<details>
<summary><b>Tools I work with</b></summary>

**Languages & Frameworks:**
![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)
![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![NodeJS](https://img.shields.io/badge/Node.js-43853D?style=for-the-badge&logo=node.js&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)

**AI & Data:**
![RAG](https://img.shields.io/badge/RAG-Retrieval_Augmented_Gen-blue?style=for-the-badge)
![LLMs](https://img.shields.io/badge/LLMs-Prompt_Engineering-green?style=for-the-badge)
![FastAPI](https://img.shields.io/badge/FastAPI-009688?style=for-the-badge&logo=fastapi&logoColor=white)

**Tools & Databases:**
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=for-the-badge&logo=mongodb&logoColor=white)

</details>

## GitHub activity

[![GitHub activity, animated contribution calendar and 3D skyline](./assets/activity.svg)](https://github.com/saimkhanniyazi2005-ops?tab=overview)

<sub>Updated daily from GitHub · [View the workflow](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/actions/workflows/activity.yml)</sub>

<details>
<summary><b>More GitHub stats and streaks</b></summary>

<p align="center">
  <img src="https://github-readme-stats.vercel.app/api?username=saimkhanniyazi2005-ops&show_icons=true&theme=radical&hide_border=true" width="48%" />
  <img src="https://github-readme-stats.vercel.app/api/top-langs/?username=saimkhanniyazi2005-ops&layout=compact&theme=radical&hide_border=true" width="48%" />
</p>

<p align="center">
  <img src="https://github-readme-streak-stats.herokuapp.com/?user=saimkhanniyazi2005-ops&theme=radical&hide_border=true" alt="GitHub Streak" />
</p>

</details>

## LeetCode practice

My accepted problems on LeetCode, grouped by difficulty, with the three most recent below.

[![LeetCode progress for KbOKLrWMhC by difficulty](./assets/leetcode.svg)](https://leetcode.com/u/KbOKLrWMhC/)

<sub>[LeetCode profile](https://leetcode.com/u/KbOKLrWMhC/) · [Checks for updates every 30 minutes](https://github.com/saimkhanniyazi2005-ops/saimkhanniyazi2005-ops/actions/workflows/leetcode.yml)</sub>

## Work with me

Interested in my Java or document search projects? I’d be happy to walk through the code and discuss the design decisions.

**[Email me about a role](mailto:saimkhanniyazi2005@gmail.com?subject=Software%20development%20opportunity)** · [Explore all projects](https://github.com/saimkhanniyazi2005-ops?tab=repositories) · [LeetCode](https://leetcode.com/u/KbOKLrWMhC/)

<p align="left">
  <img src="https://komarev.com/ghpvc/?username=saimkhanniyazi2005-ops&label=Profile%20views&color=0e75b6&style=flat" alt="Profile Views" />
</p>
