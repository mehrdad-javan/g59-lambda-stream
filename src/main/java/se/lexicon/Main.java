package se.lexicon;

import java.util.ArrayList;
import java.util.List;

public class Main {


    public static TaskFilter highPriority = (todo) -> todo.getPriority() >= 4; // urgent task
    public static TaskFilter mediumPriority = (t) -> t.getPriority() == 3;     // normal task
    public static TaskFilter smallPriority = (t) -> t.getPriority() <= 2;      // small task
    public static TaskFilter completed = (t) -> t.isCompleted();      // already done
    public static TaskAction markAsDone = (t) -> t.setCompleted(true);
    public static TaskAction increasePriority = (t) -> t.setPriority(t.getPriority() + 1);


    void main(){
        List<Todo> todos = new ArrayList<>();
        todos.add(new Todo("Fix bugs", 2, false));
        todos.add(new Todo("Write tests", 1, false));
        todos.add(new Todo("Deploy app", 3, false));
        todos.add(new Todo("Refactor code", 1, true));
        todos.add(new Todo("Update documentation", 1, false));
        todos.add(new Todo("Investigate production issue", 5, false));
        todos.add(new Todo("Code review PR #42", 2, true));
        todos.add(new Todo("Optimize database query", 4, false));
        todos.add(new Todo("Plan next sprint", 3, true));
        todos.add(new Todo("Clean up warnings", 2, false));
        todos.add(new Todo("Improve UI layout", 3, false));
        todos.add(new Todo("Release hotfix", 5, true));

        for (Todo todo : todos) {
            System.out.println("Todo:" + todo);
        }

        // boolean matches(Todo todo);

        System.out.println("--------Filter Results----------");
        System.out.println("High priority tasks:");
        System.out.println(findTasks(todos, highPriority));
        System.out.println("--------------------------------");
        System.out.println("Medium priority tasks:");
        System.out.println(findTasks(todos, mediumPriority));
        System.out.println("--------------------------------");
        System.out.println("Completed tasks:");
        System.out.println(findTasks(todos, completed));

        System.out.println("---------------------------------");
        System.out.println(findTasksAndUpdate(todos, highPriority, markAsDone));
        System.out.println("---------------------------------");
        System.out.println(findTasksAndUpdate(todos, mediumPriority, increasePriority));



    }

    public static List<Todo> findTasks(List<Todo> todos, TaskFilter filter){
        List<Todo> filteredList = new ArrayList<>();
        for (Todo todo : todos) {
            if (filter.matches(todo)){
                filteredList.add(todo);
            }
        }
        return filteredList;
    }


    public static List<Todo> findTasksAndUpdate(List<Todo> todos, TaskFilter filter, TaskAction action){
        List<Todo> filteredList = new ArrayList<>();
        for (Todo todo : todos) {
            if (filter.matches(todo)){
                action.run(todo);
                filteredList.add(todo);
            }
        }
        return filteredList;
    }



}
