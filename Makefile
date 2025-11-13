.PHONY: install-brew install-java install-gradle install-all help test test-watch

help:
	@echo "Available targets:"
	@echo "  install-brew    - Install Homebrew (if not already installed)"
	@echo "  install-java    - Install the latest Java version using Homebrew"
	@echo "  install-gradle  - Install the latest Gradle version using Homebrew"
	@echo "  install-all     - Install Homebrew, Java, and Gradle"
	@echo "  test            - Run tests once"
	@echo "  test-watch      - Run tests continuously (watch mode)"

install-brew:
	@command -v brew >/dev/null 2>&1 || /bin/bash -c "$$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
	@echo "Homebrew installation complete!"

install-java: install-brew
	brew install java
	@echo "Latest Java version installed successfully!"

install-gradle: install-brew
	brew install gradle
	@echo "Latest Gradle version installed successfully!"

install-all: install-brew install-java install-gradle
	@echo "All installations complete!"

test:
	./gradlew test

test-watch:
	./gradlew test --continuous
