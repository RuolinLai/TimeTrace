# TimeTrace

TimeTrace is a desktop time-tracking app that records how you spend time on your tasks and turns that data into charts. It helps you understand where your time has gone, stay aware of distractions, and improve your focus.

## Download

Get the latest Windows installer, `TimeTrace-Setup-<version>.exe`, from the [Releases](https://github.com/RuolinLai/TimeTrace/releases) page.

1. Run the installer. No administrator rights and no Java installation are needed.
2. Open TimeTrace from the desktop shortcut or the Start menu.

Windows SmartScreen may say "Windows protected your PC" because the installer isn't code-signed. Click **More info**, then **Run anyway**.

## Features

### Home & Create Task Session
The Home page shows today's work: each task's name, total time spent, and focus rate. Press **Start to Work!** to create a new task session by entering:

- Task name
- Expected time to finish the task

![Home page](screenshot/menu.png)

### Task Timer
While a task is running, TimeTrace shows a small timer window with the task name, elapsed time, and start time, and helps you stay accountable.

<img src="screenshot/timer.png" alt="Task timer" width="280">

#### Reminder
Every `n` minutes, TimeTrace checks in to ask whether you are still working. If you are not, it asks what you are doing instead. The interval `n` can be changed in **Setting**.

#### Mark
The **Mark** button tells TimeTrace that you are going to do something else. It is recorded as **not-working** time, so distractions are captured accurately.

#### Done
The **Done** button ends the task and opens the **Task Done** scene, which shows:

- Total time spent on the task, compared with the expected time
- Total distracted / not-working time and how many times you were distracted
- Focus rate
- Time distribution for the task

![Task Done scene](screenshot/task-done.png)

### Analysis
The **Analysis** page lets you review your history to see your habits over time.

#### Daily records
Pick a date to see every task from that day, with its distracted time and total time spent, plus your overall focus rate.

![Analysis: daily records](screenshot/analysis1.png)

#### Distracted time
A bar chart compares how long you were distracted during each task, and TimeTrace points out the task where you get distracted the longest.

![Analysis: distracted time](screenshot/analysis2.png)

#### Time distribution
A pie chart shows how your time was split across tasks. From here, **Ask AI** opens the AI chat.

![Analysis: time distribution](screenshot/analysis3.png)

### AI Analysis
Chat with an AI assistant that has loaded your task data. It can:

- Identify which tasks received too much time
- Analyze why a task may have taken so long
- Evaluate whether the time spent was reasonable
- Give advice on how to improve time management and focus

![AI chat](screenshot/ai-chat.png)

AI analysis uses your own free Groq API key:

1. Create a key at [console.groq.com/keys](https://console.groq.com/keys).
2. In TimeTrace, open **Setting**, paste it into **Groq API key**, and press **Enter**.

The key is saved on your computer, so you only enter it once.

### Setting
Press **Enter** in a field to save it. All settings are remembered between runs.

- Check-in interval (minutes)
- Sound effect volume (%)
- Groq API key

![Setting page](screenshot/setting.png)

## How It Works

1. Create a task and enter the expected duration.
2. Start the timer.
3. Receive periodic reminders every `n` minutes.
4. Use **Mark** when switching to something else.
5. Press **Done** when finished.
6. Review the task summary in the **Task Done** scene.
7. Explore charts and records across tasks.
8. Use AI analysis to find patterns and improve.

## Usage Example

1. Create a task called `Write project report`.
2. Set the expected time to `90 minutes`.
3. Start the task timer.
4. Every `15 minutes`, TimeTrace asks if you are still working.
5. If you switch to social media, click **Mark**.
6. When the report is finished, click **Done**.
7. View total time, distraction time, focus rate, and time distribution.
8. Check charts and AI analysis to understand your habits.

## Your Data

Task records are stored locally as text files:

- Installed app: `%APPDATA%\TimeTrace\data`
- Running from source: the project's `data/` folder

Settings and the API key are stored in your Windows user profile. Nothing is uploaded except the messages you send to the AI chat.

## Tech Stack

- Java 17
- JavaFX 21 (FXML + CSS)
- LangChain4j with the Groq API (OpenAI-compatible)
- Maven

## Build From Source

Requirements: JDK 17 or newer and Maven.

```
mvn javafx:run          # run the app
mvn clean package       # build target/TimeTrace-1.0-SNAPSHOT.jar
```

To build the Windows installer you also need [WiX Toolset v3](https://wixtoolset.org/). Check the paths at the top of `build-installer.ps1`, then run:

```
powershell -ExecutionPolicy Bypass -File .\build-installer.ps1
```

The installer is written to `output\`.

## Roadmap

- [x] Task creation
- [x] Task timer and reminder system
- [x] **Mark** and **Done** actions
- [x] **Task Done** scene
- [x] Pie charts, bar charts, and grid/table views
- [x] AI analysis
- [x] Data persistence
- [x] User settings for reminder interval, volume, and API key
- [x] Windows installer
- [ ] Data export

## Contributing

Contributions, ideas, and feedback are welcome. Please open an issue or submit a pull request.

## License

License TBD.
