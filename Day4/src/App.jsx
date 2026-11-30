
import { useState } from "react";
import "./App.css";

function App() {

  const [tasks, setTasks] = useState([
    { id: 1, name: "task 1", completed: false },
    { id: 2, name: "task 2", completed: false }
  ]);

  const [taskInput, setTaskInput] = useState("");
  const [search, setSearch] = useState("");

  // Add Task
  const addTask = () => {
    if (taskInput.trim() === "") {
      return;
    }

    const newTask = {
      id: Date.now(),
      name: taskInput.trim(),
      completed: false
    };

    setTasks([...tasks, newTask]);
    setTaskInput("");
  };

  // Delete Task
  const deleteTask = (id) => {
    setTasks(tasks.filter((task) => task.id !== id));
  };

  // Complete or Undo Task
  const toggleTask = (id) => {
    setTasks(
      tasks.map((task) =>
        task.id === id
          ? { ...task, completed: !task.completed }
          : task
      )
    );
  };

  // Clear All Tasks
  const clearAll = () => {
    setTasks([]);
  };

  // Task Count
  const totalTask = tasks.length;

  const completedTask = tasks.filter(
    (task) => task.completed
  ).length;

  const pendingTask = totalTask - completedTask;

  // Search Task
  const filteredTasks = tasks.filter((task) =>
    task.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="container">

      <h1>To Do App</h1>

      <h2>Total Task : {totalTask}</h2>

      <h2>Total Completed Task: {completedTask}</h2>

      <h2>Total Pending Task: {pendingTask}</h2>

      <hr />

      <input
        type="text"
        placeholder="enter a search"
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <br />

      <input
        type="text"
        placeholder="enter a task"
        value={taskInput}
        onChange={(e) => setTaskInput(e.target.value)}
        onKeyDown={(e) => {
          if (e.key === "Enter") {
            addTask();
          }
        }}
      />

      <button onClick={addTask}>Add</button>

      <button onClick={clearAll}>Clear All</button>

      <hr />

      <ul>
        {filteredTasks.map((task) => (
          <li key={task.id}>

            <span className={task.completed ? "completed" : ""}>
              {task.name}
            </span>

            <button onClick={() => toggleTask(task.id)}>
              {task.completed ? "undo" : "completed"}
            </button>

            <button onClick={() => deleteTask(task.id)}>
              delete
            </button>

          </li>
        ))}
      </ul>

    </div>
  );
}

export default App;
