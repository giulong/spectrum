package io.github.giulong.spectrum.drivers;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import io.appium.java_client.remote.AppiumRemoteWebDriver;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.github.giulong.spectrum.drivers.Appium.AppiumDriverLocalServiceAdapter;
import io.github.giulong.spectrum.drivers.Appium.AppiumServiceBuilderAdapter;
import io.github.giulong.spectrum.interfaces.BiDiDriver;
import io.github.giulong.spectrum.utils.Configuration;

import lombok.AllArgsConstructor;
import lombok.Generated;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.remote.service.DriverService;

@Slf4j
public abstract class Appium<T extends MutableCapabilities, U extends AppiumRemoteWebDriver> extends Driver<T, AppiumDriverLocalServiceAdapter, AppiumServiceBuilderAdapter>
        implements BiDiDriver<T> {

    public static final String APP_CAPABILITY = "app";

    public abstract U buildDriverFor(URL url);

    @Override
    public DriverService.Builder<AppiumDriverLocalServiceAdapter, AppiumServiceBuilderAdapter> getDriverServiceBuilder() {
        final Configuration.Environments.Appium.Service service = configuration.getEnvironments().getAppium().getService();

        return new AppiumServiceBuilderAdapter(new AppiumServiceBuilder()
                .withIPAddress(service.getIpAddress())
                .usingPort(service.getPort())
                .withTimeout(service.getTimeout()));
    }

    Map<String, Object> adjustCapabilitiesFrom(final Map<String, Object> configurationCapabilities) {
        final String app = (String) configurationCapabilities.get(APP_CAPABILITY);
        if (app != null) {
            log.debug("Adjusting capabilities for {}", getClass().getSimpleName());
            final Path appPath = Path.of(app);

            if (!appPath.isAbsolute()) {
                final String absoluteAppPath = appPath.toAbsolutePath().toString();
                log.warn("Converting app path '{}' to absolute: '{}'", appPath, absoluteAppPath);
                configurationCapabilities.put(APP_CAPABILITY, absoluteAppPath);
            }
        }

        return configurationCapabilities;
    }

    @Generated
    public static class AppiumDriverLocalServiceAdapter extends DriverService {

        private static final String MESSAGE = "This is just an adapter to make AppiumDriverLocalService still extend DriverService";

        protected AppiumDriverLocalServiceAdapter(@Nullable final File executable, final int port, final Duration timeout, @Nullable final List<String> args,
                                                  @Nullable final Map<String, String> environment) throws IOException {
            super(executable, port, timeout, args, environment);
        }

        @Override
        public @NonNull String getDriverProperty() {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        protected @NonNull String getDriverEnvironmentVariable() {
            throw new UnsupportedOperationException(MESSAGE);
        }
    }

    @Getter
    @Generated
    @AllArgsConstructor
    public static class AppiumServiceBuilderAdapter extends DriverService.Builder<AppiumDriverLocalServiceAdapter, AppiumServiceBuilderAdapter> {

        private static final String MESSAGE = "This is just an adapter to make AppiumServiceBuilder still extend DriverService.Builder";

        private AppiumServiceBuilder appiumServiceBuilder;

        @Override
        public int score(final @NonNull Capabilities capabilities) {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        protected void loadSystemProperties() {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        protected @NonNull List<String> createArgs() {
            throw new UnsupportedOperationException(MESSAGE);
        }

        @Override
        protected @NonNull AppiumDriverLocalServiceAdapter createDriverService(final @NonNull File exe, final int port, final @NonNull Duration timeout,
                                                                               final @NonNull List<String> args,
                                                                               final @NonNull Map<String, String> environment) {
            throw new UnsupportedOperationException(MESSAGE);
        }
    }
}
