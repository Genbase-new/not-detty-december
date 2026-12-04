let previous = 0;
let beforePrevious = 1;

while (beforePrevious <= 100) {
  console.log(beforePrevious);

  const fibonacci = previous + beforePrevious;

  previous = beforePrevious;
  beforePrevious = fibonacci;
}
