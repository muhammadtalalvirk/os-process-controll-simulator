# MemOSim: OS Memory & Process Simulator

MemOSim is an interactive, desktop-based Operating System simulation tool written in Java. It provides a visual representation of how a modern OS manages CPU process scheduling and dynamic memory allocation simultaneously.

![License](https://img.shields.io/github/license/YOUR_USERNAME/YOUR_REPO_NAME)
![Java Version](https://img.shields.io/badge/Java-17%2B-orange)

---

## ✨ Features

### 🧵 Process Management
* **Interactive Control:** Create, pause, resume, and kill processes on the fly.
* **Scheduling Algorithms:**
  * First-Come, First-Served (FCFS)
  * Shortest Job First (SJF)
  * Round Robin (RR) with configurable time quantum.

### 🧠 Memory Management
* **Visual Memory Map:** Watch a contiguous memory block fragment and defragment in real-time.
* **Allocation Strategies:**
  * **First Fit:** Allocates the first hole that is big enough.
  * **Best Fit:** Allocates the smallest hole that is big enough.
  * **Worst Fit:** Allocates the largest available hole.
* **Compaction:** Simulate memory defragmentation when allocation fails.


## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK) 17** or higher.
* **Maven** or **Gradle** (Optional, but recommended for dependency management).

### Installation & Running

1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git](https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git)
   cd YOUR_REPO_NAME