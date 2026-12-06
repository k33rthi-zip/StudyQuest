package entity;

import java.time.LocalDate;

/**
 * A task with a title, due date, priority and note that can be marked complete.
 */
public class Task {
  private final String id;
  private final String title;
  private final LocalDate dueDate;
  private final int priority;   // 1 low, 2 mid, 3 high
  private final String note;
  private boolean completed;

  /**
   * Constructs a Task that starts out incomplete.
   *
   * @param id       the unique id of the task
   * @param title    the title of the task, which must not be blank
   * @param dueDate  the due date of the task, which must not be null
   * @param priority the priority: 1 for low, 2 for mid and 3 for high
   * @param note     the note for the task, or null for none
   * @throws IllegalArgumentException if the title is blank, the due date is null or the
   *                                  priority is not 1, 2 or 3
   */
  public Task(String id, String title, LocalDate dueDate, int priority, String note) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Add a title to the task");
    }

    if (dueDate == null) {
      throw new IllegalArgumentException("Due date cannot be missing");
    }

    if (priority < 1 || priority > 3) {
      throw new IllegalArgumentException("Priority must be 1, 2 or 3");
    }
    this.id = id;
    this.title = title;
    this.dueDate = dueDate;
    this.priority = priority;
    this.note = note == null ? "" : note;
    this.completed = false;

  }

  public String getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public int getPriority() {
    return priority;
  }

  public String getNote() {
    return note;
  }

  public boolean isCompleted() {
    return completed;
  }

  /**
   * Marks the task as completed.
   */
  public void markComplete() {
    this.completed = true;
  }

  /**
   * Checks whether the task is overdue.
   *
   * @param today the date to compare the due date with
   * @return true if the task is not completed and its due date is before today
   */
  public boolean isOverdue(LocalDate today) {
    return !completed && dueDate.isBefore(today);
  }
}