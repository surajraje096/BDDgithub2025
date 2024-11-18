package testrunner;

import java.io.File;

import org.junit.runner.RunWith;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features="D:\\Java_Program\\BDDselenium\\src\\test\\resources\\Feature\\Login.feature"
,glue={"Stepdefination"},
	monochrome=true,
	plugin = { "pretty" }

	
	
	
	)


public class MyRunner extends AbstractTestNGCucumberTests{
	
	
	
}
