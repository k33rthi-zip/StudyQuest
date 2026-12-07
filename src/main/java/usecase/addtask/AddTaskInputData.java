package usecase.addtask;

/**
 * The input data for the Add Task Use Case.
 */
public class AddTaskInputData {

  private final String title;
  private final String dueDate;        // raw text, YYYY-MM-DD
  private final int priority;
  private final String note;
  private final boolean confirmPastDue;

  /**
   * Creates the input data.
   *
   * @param title the task title
   * @param dueDate the due date as typed (YYYY-MM-DD)
   * @param priority 1 (low), 2 (mid) or 3 (high)
   * @param note optional note text
   * @param confirmPastDue true if the student already agreed to a past due date
   */
  public AddTaskInputData(String title, String dueDate, int priority, String note,
                          boolean confirmPastDue) {
    this.title = title;
    this.dueDate = dueDate;
    this.priority = priority;
    this.note = note;
    this.confirmPastDue = confirmPastDue;
  }

  public String getTitle() {
    return title;
  }

  public String getDueDate() {
    return dueDate;
  }

  public int getPriority() {
    return priority;
  }

  public String getNote() {
    return note;
  }

  public boolean isConfirmPastDue() {
    return confirmPastDue;
  }
}