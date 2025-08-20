package sn.cmu.sitfac.config;

import java.io.FileReader;

import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Properties specific to Sitfac.
 * <p>
 * Properties are configured in the application.yml file. See
 * {@link io.github.jhipster.config.JHipsterProperties} for a good example.
 */
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)
public class ApplicationProperties {
    private String restUrlAdmin;
    private String restUrlFinance;
    private String restUrlGestam;
    private String restUrlSitfac;
    private String restUrlGestionStock;
    private String restUrlGestUdam;
    public String getRestUrlAdmin() {
        return restUrlAdmin;
    }

    public void setRestUrlAdmin(String restUrlAdmin) {
        this.restUrlAdmin = restUrlAdmin;
    }

    public String getRestUrlFinance() {
        return restUrlFinance;
    }

    public void setRestUrlFinance(String restUrlFinance) {
        this.restUrlFinance = restUrlFinance;
    }

    public String getRestUrlGestam() {
        return restUrlGestam;
    }

    public void setRestUrlGestam(String restUrlGestam) {
        this.restUrlGestam = restUrlGestam;
    }

    public String getRestUrlSitfac() {
        return restUrlSitfac;
    }

    public void setRestUrlSitfac(String restUrlSitfac) {
        this.restUrlSitfac = restUrlSitfac;
    }

    public String getRestUrlGestionStock() {
        return restUrlGestionStock;
    }

    public void setRestUrlGestionStock(String restUrlGestionStock) {
        this.restUrlGestionStock = restUrlGestionStock;
    }

    public String getRestUrlGestUdam() {
        return restUrlGestUdam;
    }

    public void setRestUrlGestUdam(String restUrlGestUdam) {
        this.restUrlGestUdam = restUrlGestUdam;
    }

    public String getProjectVersion() {
        MavenXpp3Reader reader = new MavenXpp3Reader();
        String version = "";
        try {
            Model model = reader.read(new FileReader("pom.xml"));
            version = model.getVersion();
        } catch (Exception e) {
            // TODO: handle exception
        }
        return version;
    }
}
