package abstractfactory;

// ================= PRODUCT INTERFACES =================

interface Button {
    void render();
}

interface Toolbar {
    void render();
}

interface Background {
    void render();
}


// ================= LIGHT THEME PRODUCTS =================

class LightButton implements Button {

    @Override
    public void render() {
        System.out.println("Light Theme Button");
    }
}

class LightToolbar implements Toolbar {

    @Override
    public void render() {
        System.out.println("Light Theme Toolbar");
    }
}

class LightBackground implements Background {

    @Override
    public void render() {
        System.out.println("Light Theme Background");
    }
}


// ================= DARK THEME PRODUCTS =================

class DarkButton implements Button {

    @Override
    public void render() {
        System.out.println("Dark Theme Button");
    }
}

class DarkToolbar implements Toolbar {

    @Override
    public void render() {
        System.out.println("Dark Theme Toolbar");
    }
}

class DarkBackground implements Background {

    @Override
    public void render() {
        System.out.println("Dark Theme Background");
    }
}


// ================= ABSTRACT FACTORY =================

interface ThemeFactory {

    Button createButton();

    Toolbar createToolbar();

    Background createBackground();
}


// ================= LIGHT FACTORY =================

class LightThemeFactory implements ThemeFactory {

    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public Toolbar createToolbar() {
        return new LightToolbar();
    }

    @Override
    public Background createBackground() {
        return new LightBackground();
    }
}


// ================= DARK FACTORY =================

class DarkThemeFactory implements ThemeFactory {

    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Toolbar createToolbar() {
        return new DarkToolbar();
    }

    @Override
    public Background createBackground() {
        return new DarkBackground();
    }
}


// ================= CLIENT =================

class Display {

    private ThemeFactory themeFactory;

    // Default Theme
    public Display() {
        themeFactory = new LightThemeFactory();
    }

    // Change Theme Dynamically
    public void changeTheme(ThemeFactory themeFactory) {
        this.themeFactory = themeFactory;
    }

    public void showButton() {
        Button button = themeFactory.createButton();
        button.render();
    }

    public void showToolbar() {
        Toolbar toolbar = themeFactory.createToolbar();
        toolbar.render();
    }

    public void showBackground() {
        Background background = themeFactory.createBackground();
        background.render();
    }
}


// ================= MAIN =================

public class Test {

    public static void main(String[] args) {

        Display display = new Display();

        System.out.println("LIGHT THEME");
        display.showButton();
        display.showToolbar();
        display.showBackground();

        // Change to Dark Theme
        display.changeTheme(new DarkThemeFactory());

        System.out.println("\nDARK THEME");
        display.showButton();
        display.showToolbar();
        display.showBackground();
    }
}