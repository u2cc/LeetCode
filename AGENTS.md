# AGENTS.md - LeetCode Practice Repository

## Project Overview
A Maven-based Java LeetCode problem-solving repository organized by topic and difficulty. The project contains algorithm implementations, daily coding challenges, and Kafka integration examples.

## Architecture & Organization

### Directory Structure
- **`src/main/java/com/leetcode/array101/`** - Array manipulation problems (13 core implementations)
  - Examples: `DuplicateZeros.java`, `MergeSortedArray.java`, `MoveZeroes.java`
  - Pattern: In-place modifications, stream-based approaches, constraint-based optimization
- **`src/main/java/com/leetcode/DailyChallenge/`** - Daily LeetCode challenges (30+ problems)
  - Examples: `AddTwoNumbers.java`, `LongestPalindrome.java`, `WordSearch.java`
  - Pattern: Many implementations are commented-out solutions for reference
- **`src/main/java/com/leetcode/models/`** - Shared data structures
  - `ListNode.java` - Linked list node (3-constructor pattern)
- **`src/main/java/com/leetcode/topinterviewquestions/`** - Interview prep problems
  - Examples: `TwoSum.java`, `ValidSudoku.java`
- **`src/main/java/kafka/`** - Kafka integration examples
  - `SimpleKafkaConsumer.java` - Consumer connecting to NAS-based Kafka broker (192.168.1.27:9092)

## Build & Development

### Build Configuration
- **Maven**: `pom.xml` with Java 15 compiler target (note: property conflict with 1.8 fallback)
- **Key Dependencies**:
  - `commons-lang3:3.12.0` - Utility functions
  - `kafka-clients:3.7.0` - Kafka integration
  - `logback-classic:1.2.11` + `slf4j-api:1.7.36` - Logging with `logback.xml` config
  - `jetbrains:annotations` - IDE annotations
- **Resource Location**: `src/main/resources/logback.xml`

### Build Commands
```bash
mvn clean compile          # Compile with Java 15 target
mvn clean compile exec:java -Dexec.mainClass="com.leetcode.array101.DuplicateZeros"
mvn clean compile exec:java -Dexec.mainClass="kafka.SimpleKafkaConsumer"
```

## Project-Specific Patterns

### Code Structure
1. **Problem Classes**: Each problem is a standalone public class with single entry method
   - Package structure matches problem category (e.g., `com.leetcode.array101.DuplicateZeros`)
   - Methods follow LeetCode API contracts (e.g., `void duplicateZeros(int[] arr)`)
   - Comprehensive Javadoc with problem description, examples, and constraints

2. **Solution Approach**: Multiple valid approaches often shown
   - Active implementation: Stream-based, collection-based transformations
   - Reference patterns: Commented solution blocks within same file for comparison
   - Example: `DuplicateZeros` uses `ArrayList` with stream collectors; optimized two-pointer approach available as reference

3. **Data Structure Conventions**:
   - Use `ListNode` from `models/` for linked list problems
   - Built with 3-constructor pattern: default, single-value, chained constructors

### Key Patterns for Agents
- **In-place array modifications**: Preferred for array101 problems (no extra space)
- **Stream API usage**: Leverages Java 8+ streams with `Collectors` for transformations
- **Comment-based documentation**: Problems include comprehensive Javadoc + inline comments
- **Kafka integration**: Uses properties-based configuration; broker IP: 192.168.1.27:9092

## Integration Points

### External Dependencies
- **Kafka**: Configured via `Properties` objects; see `SimpleKafkaConsumer` for pattern (StringSerializer)
- **Logging**: Logback configured in `src/main/resources/logback.xml`; use SLF4J facade
- **Common Utilities**: Apache Commons Lang3 for string/array operations

### Cross-Component Communication
- Models (`ListNode`) shared across DailyChallenge and topinterviewquestions
- Kafka consumer is standalone utility in separate `kafka` package
- Problem implementations are independent (no inter-class dependencies except shared models)

## Developer Workflows

### Adding New Problems
1. Create class in appropriate package (e.g., `com.leetcode.array101`)
2. Include full Javadoc with problem statement, examples, constraints
3. Implement public method matching LeetCode API
4. Add reference solutions as comments if exploring alternatives
5. Use `@author` tag (convention: `@author u2cc`)

### Testing Approach
- No formal test suite; main methods in individual classes for manual testing
- Run via Maven exec plugin with explicit main class specification
- Compile target Java 15 but compatible with Java 8 runtime

### Debugging Kafka Issues
- Verify broker connectivity: Check 192.168.1.27:9092 NAS availability
- Enable logback verbose logging in `logback.xml` for detailed consumer logs
- Consumer properties: `auto.offset.reset=earliest` starts from beginning

## Critical Conventions

- **Package naming**: Mirrors LeetCode categories/sections (array101, DailyChallenge, topinterviewquestions)
- **File naming**: PascalCase matching class name (e.g., `DuplicateZeros.java`)
- **Method signatures**: Match LeetCode problem contracts exactly for easy copy-paste to platform
- **Compiler mismatch**: pom.xml declares Java 15 but has 1.8 fallback property - use 15 for local development
- **Logging framework**: SLF4J with Logback, configured via XML resource file

## Workflow Tips for Agents
- Check `target/classes/` for compiled bytecode to verify build success
- Refer to DailyChallenge folder for complex pattern examples (30+ problems)
- Use `models/ListNode` for any linked list work - don't recreate node definitions
- When adding Kafka usage: follow `SimpleKafkaConsumer` pattern for Properties setup

