package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.DetectorDeSpam;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IDetectorDeSpam;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DetectorDeSpam implements IDetectorDeSpam {

    private static final List<String> CORPUS_SPAM = List.of(
            "¡Atención! Gana dinero rápido desde casa sin esfuerzo. No necesitas experiencia previa. Solo debes registrarte y comenzar a recibir pagos diarios por tareas simples como ver videos, completar encuestas y compartir enlaces. Miles de personas ya están generando ingresos mensuales trabajando desde la comodidad de su hogar. No dejes pasar esta oportunidad única y exclusiva. Haz clic en el enlace a continuación y comienza a ganar dinero hoy mismo sin invertir nada. Oferta válida por tiempo limitado.",
            "Felicidades, has sido seleccionado para recibir un premio exclusivo totalmente gratis. Solo tienes que hacer clic en el enlace que aparece a continuación y completar un pequeño formulario con tus datos personales para reclamar tu recompensa. Esta promoción es por tiempo limitado y solo está disponible para un número reducido de usuarios seleccionados. No pierdas esta increíble oportunidad de recibir productos gratuitos y ganar dinero en efectivo simplemente por participar. No es una broma, haz clic ya.",
            "¿Estás cansado de tu trabajo actual? Tenemos la solución ideal para ti. Trabaja desde casa solo 2 horas al día y gana más de 50.000 pesos al mes. Nuestro sistema automatizado lo hace todo por ti. No necesitas vender nada ni contactar a nadie. Simplemente regístrate, comparte enlaces y mira cómo crecen tus ganancias. Miles de personas ya cambiaron sus vidas con este método revolucionario. No esperes más, actúa ahora y empieza a vivir como siempre soñaste, sin jefes y sin horarios.",
            "asklfjsdgkljgkldjlgkjadskljasklfjaslkfjasklfjklgjidsjgoisdfkeoipwkrioewjgiosdjkgosdjfoeiwgjkñldskfaoñsdjkiasjfkpasdjgkasdljfoisajsajgkodsjoisajfoisajkdlñwkeopwfla´pgld´hosdfp´hasdasdgdfhdhjtjkjkfhdstertewrwtwtklvmsdv,slcx.vopsdkeiwojtworqplwr,lpdgmoisdjgsoidf,eopmtkrpelyhjpsfdgjpods,epwotewopiypireiyopskgspod,posdmgopewjktoypewtldsp´v,sdogkmpowe,r{ñ32q.réwñlghp´fdslh0´psltepkypojedh9isd'gplwep0´60oi3469i57po,ñ{sgp´sd,gos´le}g,.{lhkmfsd{khspr,hñlrhmkoskgop,se{ñtlrh´prk,a+haekrlhopkfd{l,hg+á",
            "¡Gana dinero fácil desde casa! Descubre cómo ganar dinero fácil y rápido sin moverte de tu casa. Esta oportunidad es única, miles de personas ya están ganando desde casa con este increíble sistema. No pierdas tiempo, gana dinero hoy mismo. Visita nuestra página web para más información y empieza ya. Gana dinero fácil, rápido y seguro desde casa sin inversión. Repite este mensaje en redes sociales y multiplica tus ingresos. ¡Ganar dinero nunca fue tan fácil! Haz clic, haz clic, haz clic ahora y empieza a ganar dinero. ¡Funciona!",
            "Este es un mensaje muy importante que debes leer hasta el final. Lo que vamos a compartir contigo cambiará tu vida para siempre. Muchas personas no lo saben, pero este secreto ha sido utilizado por grandes empresarios, celebridades y líderes mundiales. Repetimos, no pierdas esta oportunidad única en la vida. Si lees este mensaje y lo compartes con 5 personas, algo increíble sucederá en tu vida. No ignores esto. Hazlo ya. Hazlo ya. Hazlo ya. La verdad está aquí, solo tienes que actuar. Esto no es una coincidencia. No te arrepentirás. Esto funciona. Esto funciona. Esto funciona…”"
    );

    @Override
    public boolean esSpam(String textoUsuario) {
        List<String> documentos = new ArrayList<>(CORPUS_SPAM);
        documentos.add(textoUsuario);

        List<Map<String, Double>> tfidfDocs = calcularTFIDF(documentos);
        Map<String, Double> tfidfUsuario = tfidfDocs.get(tfidfDocs.size() - 1);

        for (int i = 0; i < CORPUS_SPAM.size(); i++) {
            double similitud = calcularSimilitudCoseno(tfidfUsuario, tfidfDocs.get(i));
            if (similitud > 0.7) {
                return true;
            }
        }
        return false;
    }

    private List<Map<String, Double>> calcularTFIDF(List<String> documentos) {
        List<List<String>> tokensPorDoc = documentos.stream()
                .map(this::tokenizar)
                .toList();

        Map<String, Integer> df = new HashMap<>();
        for (List<String> tokens : tokensPorDoc) {
            Set<String> unicos = new HashSet<>(tokens);
            for (String palabra : unicos) {
                df.put(palabra, df.getOrDefault(palabra, 0) + 1);
            }
        }

        int totalDocs = documentos.size();
        List<Map<String, Double>> tfidfList = new ArrayList<>();

        for (List<String> tokens : tokensPorDoc) {
            Map<String, Double> tf = new HashMap<>();
            for (String palabra : tokens) {
                tf.put(palabra, tf.getOrDefault(palabra, 0.0) + 1);
            }

            for (String palabra : tf.keySet()) {
                tf.put(palabra, tf.get(palabra) / tokens.size());
            }

            Map<String, Double> tfidf = new HashMap<>();
            for (String palabra : tf.keySet()) {
                double idf = Math.log((double) totalDocs / (1 + df.getOrDefault(palabra, 1)));
                tfidf.put(palabra, tf.get(palabra) * idf);
            }

            tfidfList.add(tfidf);
        }

        return tfidfList;
    }

    private double calcularSimilitudCoseno(Map<String, Double> vec1, Map<String, Double> vec2) {
        Set<String> todasLasPalabras = new HashSet<>();
        todasLasPalabras.addAll(vec1.keySet());
        todasLasPalabras.addAll(vec2.keySet());

        double dotProduct = 0.0;
        double normVec1 = 0.0;
        double normVec2 = 0.0;

        for (String palabra : todasLasPalabras) {
            double v1 = vec1.getOrDefault(palabra, 0.0);
            double v2 = vec2.getOrDefault(palabra, 0.0);
            dotProduct += v1 * v2;
            normVec1 += v1 * v1;
            normVec2 += v2 * v2;
        }

        if (normVec1 == 0 || normVec2 == 0) return 0.0;

        return dotProduct / (Math.sqrt(normVec1) * Math.sqrt(normVec2));
    }

    private List<String> tokenizar(String texto) {
        return Arrays.stream(texto.toLowerCase().replaceAll("[^a-záéíóúñü\\s]", "").split("\\s+"))
                .filter(p -> p.length() > 2)
                .collect(Collectors.toList());
    }
}
