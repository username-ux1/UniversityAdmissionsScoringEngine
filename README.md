Here’s a ready-to-copy `README.md` for your project:

```markdown
# University Admissions Scoring Engine

A Java project that computes merit lists for university admissions based on applicants' exam and interview scores. The project normalizes scores, applies weighted calculations, and generates merit and waitlists while considering category-based quotas.

## Features
- Load applicants from CSV
- Normalize and compute weighted scores
- Generate merit lists and waitlists
- Handle category-based quotas
- Export results to CSV or text files

## Project Structure
```

src/       # Java source files
data/      # Input CSV and config files
bin/       # Compiled .class files (ignored in Git)
README.md  # Project documentation

```

## Installation / Setup
1. Clone the repository:
```

git clone <repository-url>

```
2. Open the project in a Java IDE (IntelliJ, Eclipse, etc.).
3. Ensure `applicants.csv` and `weights.cfg` are in the `data/` folder.
4. Run `AdmissionEngine.java`.

## Usage
- Add applicant data in `data/applicants.csv`.
- Configure weightages in `data/weights.cfg`.
- Run the main class `AdmissionEngine.java`.
- Check `result.txt` or exported CSV for merit and waitlists.

## Example Input

**applicants.csv**
```

ID,Name,Category,ExamScore,InterviewScore
1,John,OC,85,90
2,Jane,BC,78,88

```

**weights.cfg**
```

examWeight=0.7
interviewWeight=0.3

```

## Notes
- `.gitignore` excludes `bin/` and temporary files.
- `result.txt` can be regenerated each run.
- Keep the `data/` folder in the project root to avoid file path errors.

## Author
Putta Durga Venkata Sai Roshini
```

