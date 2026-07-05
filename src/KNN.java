import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;


public class KNN {

    private List<Iris> trainingSet;
    private int k;

    public KNN(String fileName, int k) {
        this.trainingSet = getDataSet(fileName);
        this.k = k;
    }

    public void classifyTestSet(String fileName) {
        List<Iris> testSet = getDataSet(fileName);

        int countOfCorrectAnswers = 0;
        for (Iris iris : testSet) {
            String classifyResult = classifyAnExample(iris);
            if(classifyResult.equals(iris.getType())){
                countOfCorrectAnswers++;
            }
        }
        System.out.println("Liczba poprawnych odpowiedzi: " + countOfCorrectAnswers);
        System.out.println("Procent poprawnych odpowiedzi: " + (((double)countOfCorrectAnswers/testSet.size())*100) + "%");
    }

    public String classifyAnExample(Iris iris) {
        double[] irisDimensions = iris.getDimensions();
        Map<Iris, Double> irisDistanceMap = new LinkedHashMap<Iris, Double>();
        List<Iris> copyOfTrainingSet = new ArrayList<>(trainingSet);
        Collections.shuffle(copyOfTrainingSet);
        for(Iris irisFromTrainingSet : copyOfTrainingSet){
            double[] irisFromTrainingSetDimensions = irisFromTrainingSet.getDimensions();
            double sumOfSquares = 0;
            for(int j=0; j<irisDimensions.length; j++){
                sumOfSquares += Math.pow(irisDimensions[j] - irisFromTrainingSetDimensions[j], 2);
            }
            double distance = Math.sqrt(sumOfSquares);
            irisDistanceMap.put(irisFromTrainingSet, distance);
        }
        List<Iris> kNearNeighboursList = irisDistanceMap.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .limit(this.k)
                .map(Map.Entry::getKey)
                .toList();

        Map<String, Long> numberByType = kNearNeighboursList.stream()
                .collect(Collectors.groupingBy(Iris::getType, Collectors.counting()));

        Long max = 0L;
        String classification = "";
        for(Map.Entry<String, Long> entry : numberByType.entrySet()){
            if(entry.getValue() > max) {
                max = entry.getValue();
                classification = entry.getKey();
            } else if(entry.getValue().equals(max)){

                for(Iris ir : kNearNeighboursList){
                    String irType = ir.getType();
                    if(irType.equals(classification)){
                        break;
                    } else if (irType.equals(entry.getKey())){
                        classification = entry.getKey();
                        break;
                    }
                }
            }
        }
        return classification;
    }

    public void loadingAndClassifyVectorsFromKeyboard() {
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println();
            System.out.println("Podaj wektor: ");
            String line = scanner.nextLine();
            if (line.equals("x")){
                break;
            }
            line = line.trim();
            String[] tmp = line.split("\\s+");
            double[] dimensions = new double[tmp.length];
            for (int i = 0; i < tmp.length; i++){
                dimensions[i] = Double.parseDouble(tmp[i].replace(',', '.'));
            }
            System.out.println(classifyAnExample(new Iris(dimensions)));
        }
    }

    public List<Iris> getDataSet(String fileName) {
        List<Iris> dataSet = new ArrayList<Iris>();
        String trainingFile = "iris_data/" + fileName;
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(trainingFile)))
        {
            String line = "";
            while((line = bufferedReader.readLine()) != null){
                line = line.trim();
                String[] tmp = line.split("\\s+");
                double[] dimensions = new double[tmp.length-1];
                String irisType = tmp[tmp.length-1];

                for (int i = 0; i < tmp.length-1; i++){
                    dimensions[i] = Double.parseDouble(tmp[i].replace(',', '.'));
                }
                dataSet.add(new Iris(dimensions, irisType));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return dataSet;
    }
}
