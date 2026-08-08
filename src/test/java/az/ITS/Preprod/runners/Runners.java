package az.ITS.Preprod.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"az.ITS.Preprod.stepDef", "az.ITS.Preprod.DriverUtils"},
        plugin = {
                "pretty",
                "json:target/cucumber-report/cucumber.json"
        },
        monochrome = true,
        tags = "@test9"
)
public class Runners {


    @AfterClass
    public static void afterClass() {

        File reportFileDirectory = new File("target/html-reports");

        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/cucumber-report/cucumber.json");

        String projectName = "Icbari Tibbi ";
        String buildNumber = "1.0";

        Configuration configuration = new Configuration(reportFileDirectory, projectName);

        configuration.setBuildNumber(buildNumber);
        configuration.addClassifications("Platform", "WEB");
        configuration.addClassifications("Browser", "Chrome");
        configuration.addClassifications("Operating System", "Windows");
        configuration.addClassifications("QA Engineer", "Afiq Feyziyev");
        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        reportBuilder.generateReports();

    }


}
