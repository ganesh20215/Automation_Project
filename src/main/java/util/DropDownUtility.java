package util;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import java.util.List;

public class DropDownUtility {

    public static Select select;

    public static void selectByVisibleText(Select select, String text){
        select.selectByVisibleText(text);
    }

    public static void selectByValue(Select select, String value) {
        select.selectByValue(value);
    }

    public static void selectByIndex(Select select, int index){
        select.selectByIndex(index);
    }

    // New: select an item from a Bootstrap (non-<select>) dropdown by visible text.
    // dropdownContainer: the element that contains the dropdown items (e.g. the <ul> or the parent)
    public static void selectBootstrapDropdownByText(WebElement dropdownContainer, String visibleText) {
        List<WebElement> items = dropdownContainer.findElements(By.cssSelector("a, button, li, .dropdown-item"));
        // try exact match first
        for (WebElement item : items) {
            if (item.getText().trim().equals(visibleText)) {
                item.click();
                return;
            }
        }
        // try case-insensitive contains match
        String target = visibleText.toLowerCase();
        for (WebElement item : items) {
            if (item.getText().toLowerCase().contains(target)) {
                item.click();
                return;
            }
        }
        throw new IllegalArgumentException("Bootstrap dropdown item with text '" + visibleText + "' not found.");
    }

}
