# Java (OOPS) Lab Archive

A maintained, Markdown-first record of Java (OOPS) laboratory work, commands, and reference material. Just the collection of practical work for Java Lab and exercises. Use this page as the starting point for the archive. It is also the repository README, so any update here appears on both GitHub and the published site.

## Overview

## Session Index

| Date       | Topic        | Source                       |
| ---------- | ------------ | ---------------------------- |
| 04-08-2026 | Experiment 1 | [Link](04-08-2026/) |
| 04-08-2026 | Experiment 2 | [Link](04-08-2026/) |
| 04-08-2026 | Experiment 3 | [Link](04-08-2026/) |
| 04-08-2026 | Experiment 4 | [Link](04-08-2026/) |
| 04-08-2026 | Experiment 5 | [Link](04-08-2026/) |
| 11-08-2026 | Experiment 6 | [Link](11-08-2026/) |
| 11-08-2026 | Experiment 7 | [Link](11-08-2026/) |
| 18-08-2026 | Experiment 8 | [Link](18-08-2026/) |
| 18-08-2026 | Experiment 9 | [Link](18-08-2026/) |
| 08-09-2026 | Experiment 10 | [Link](08-09-2026/) |
| 08-09-2026 | Experiment 11 | [Link](08-09-2026/) |
| 08-09-2026 | Experiment 12 | [Link](08-09-2026/) |
| 15-09-2026 | Experiment 13 | [Link](15-09-2026/) |
| 15-09-2026 | Experiment 14 | [Link](15-09-2026/) |
| 15-09-2026 | Experiment 15 | [Link](15-09-2026/) |
| 29-09-2026 | Experiment 16 | [Link](29-09-2026/) |
| 29-09-2026 | Experiment 17 | [Link](29-09-2026/) |
| 14-12-2026 | Experiment 18 | [Link](14-12-2026/) |
| 14-12-2026 | Experiment 19 | [Link](14-12-2026/) |
| 14-12-2026 | Experiment 20 | [Link](14-12-2026/) |
| 14-12-2026 | Experiment 21 | [Link](14-12-2026/) |
| 14-12-2026 | Experiment 22 | [Link](14-12-2026/) |

## PDF Library

### Notes

| PDF              | Source                                                                             |
| ---------------- | ---------------------------------------------------------------------------------- |
| Dummies For Java | [Link](https://spreadsheets600.github.io/Java-Programs/Books/Java-For-Dummies.pdf) |

### Questions

| PDF  | Source                                                   |
| ---- | -------------------------------------------------------- |
| Soon | [Link](https://github.com/SpreadSheets600/Java-Programs) |

## Writing A Practical

Use clear sections so each record is easy to scan:

1. Aim
2. Code
3. Output

Use fenced code blocks for commands and output. The published site keeps every command line readable on desktop and mobile.

```bash
grep -R "TODO" .
git status --short
```

## Publish

This repository holds **content only** (Markdown + assets). The site generator lives separately in [markdown-archive-engine](https://github.com/SpreadSheets600/markdown-archive-engine); GitHub Actions checks it out on every push to `main`, builds the site, and publishes it to GitHub Pages.

To preview locally, clone the engine next to your content:

```bash
git clone https://github.com/SpreadSheets600/markdown-archive-engine .engine
cd .engine && npm install && npm run dev
```
