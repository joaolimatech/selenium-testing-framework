package com.demoqa.pages.widgets;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import util.DropDownUtility;
import util.JavascriptUtility;

import java.util.List;

import static util.DropDownUtility.*;

public class SelectMenuPage extends  WidgetPage{
    private By standartMultiSelect = By.id("cars");

    public void selectStandartMulti(String visibleText){
        JavascriptUtility.scrollToElementJS(standartMultiSelect);
//        Select select = new Select(find(standartMultiSelect));
//        select.selectByVisibleText(visibleText);
        selectByVisibleText(standartMultiSelect, visibleText);
    }

    public void selectStandartMulti(int index){
        JavascriptUtility.scrollToElementJS(standartMultiSelect);
        selectByIndex(standartMultiSelect, index);
    }

    public void deselectStandardtMulti(String value){
        JavascriptUtility.scrollToElementJS(standartMultiSelect);
        deselectByValue(standartMultiSelect,value);
    }

    public List<String> getAllSelectedStandartMultiOptions(){
        return getAllSelectedOptions(standartMultiSelect);
    }


}
