package com.tallence.formeditor.cae.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "core-forms.cae")
public class FormEditorCaeConfigurationProperties {

  private String googleReCaptchaWebsiteSecret = "";
  private String googleReCaptchaServerSecret = "";
  /**
   * Demo mode for spam protection: no Google keys needed, every submit is accepted. Never use in production.
   */
  private boolean googleReCaptchaDemoMode = false;

  public boolean isGoogleReCaptchaDemoMode() {
    return googleReCaptchaDemoMode;
  }

  public void setGoogleReCaptchaDemoMode(boolean googleReCaptchaDemoMode) {
    this.googleReCaptchaDemoMode = googleReCaptchaDemoMode;
  }

  public String getGoogleReCaptchaWebsiteSecret() {
    return googleReCaptchaWebsiteSecret;
  }

  public void setGoogleReCaptchaWebsiteSecret(String googleReCaptchaWebsiteSecret) {
    this.googleReCaptchaWebsiteSecret = googleReCaptchaWebsiteSecret;
  }

  public String getGoogleReCaptchaServerSecret() {
    return googleReCaptchaServerSecret;
  }

  public void setGoogleReCaptchaServerSecret(String googleReCaptchaServerSecret) {
    this.googleReCaptchaServerSecret = googleReCaptchaServerSecret;
  }
}
