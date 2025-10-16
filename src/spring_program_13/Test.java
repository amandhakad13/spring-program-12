package spring_program_13;

import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class Test {
	
	public static void main(String[] args) {
		
		ExpressionParser parser = new SpelExpressionParser();
		Expression expression = parser.parseExpression(" 'Hello World' ");
		Object obj = expression.getValue();
		System.out.println(obj);
	}
}
