package se.lexicon;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class UtilFunctionDemo {

    void main(){
        Predicate<Todo> isDone = (todo) -> todo.isCompleted();
        Predicate<Todo> notCompelted = (todo) -> !todo.isCompleted();

        Function<Todo,String> todoToTitle  = (todo) -> todo.getTitle();
        Function<Double,Double> fahrenheitToCelsius = (temp) -> (temp - 32) * 5/9;

        Consumer<Todo> updateToCompleted = (todo) -> todo.setCompleted(true);
    }
}
