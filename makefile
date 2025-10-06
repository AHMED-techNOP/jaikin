clean:
	@rm -rf build

run:
	@javac src/*.java  -d build
	@java -cp build src/Main