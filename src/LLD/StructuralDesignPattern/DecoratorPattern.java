package LLD.StructuralDesignPattern;

import java.util.Objects;

/**
 * <h1>decorator design pattern</h1>
 <h2>Solving problem - Helps to add multiple features to the base class by making a chain one by on</h2>
 <h2>Solving Problem- Text renderer--> Bold-->Bold+Italic+Bold+Italic+underlined we cannot have all combo classes</h2>

  */

interface TextRenderer{
    String textFormatter();
}

class  BoldTextRenderer implements  TextRenderer{

    String currentText;
    @Override
    public String textFormatter() {
        return "B+"+currentText+"B";
    }

    BoldTextRenderer(String string){
        this.currentText=string;
    }

    @Override
    public boolean equals(Object o) {

        if (o== null || getClass() !=o.getClass()) return  false;
        BoldTextRenderer nr= (BoldTextRenderer) o;
         return this.currentText.equals(nr.currentText);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(currentText);
    }
}

// Abstarcting decorators

abstract  class TextDecorators implements TextRenderer {

    protected final TextRenderer innerTextRendered;

    public TextDecorators(TextRenderer innerTextRendered) {
        this.innerTextRendered = innerTextRendered;
    }

}


class ItalicTextRenderer extends TextDecorators{

    public ItalicTextRenderer(TextRenderer innerTextRendered) {
        super(innerTextRendered);
    }

    @Override
    public String textFormatter() {
        return "I"+innerTextRendered.textFormatter()+"I";
    }
}

class UnderLinetextDecorator extends TextDecorators{

    public UnderLinetextDecorator(TextRenderer innerTextRendered) {
        super(innerTextRendered);
    }

    @Override
    public String textFormatter() {
        return "__"+innerTextRendered.textFormatter()+"__";
    }
}


public class DecoratorPattern {

    static void main() {

        TextRenderer textRenderer= new UnderLinetextDecorator(new ItalicTextRenderer(new BoldTextRenderer("[[Text]]")));
        System.out.println(textRenderer.textFormatter());
    }
}
