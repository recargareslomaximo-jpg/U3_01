package

import mx.edu.universidad.presidentesapi.model.Presidente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica de negocio para gestionar
 * la lista de Presidentes de México.
 *
 * La anotación @Service le indica a Spring que esta clase
 * es un componente de la capa de servicio.
 */
@Service
public class PresidenteService {

    // Lista en memoria con todos los presidentes de México (era moderna)
    private final List<Presidente> presidentes = new ArrayList<>();

    /**
     * Constructor: inicializa la lista con todos los presidentes.
     * Los IDs son simples identificadores consecutivos, sin orden histórico obligatorio.
     */
    public PresidenteService() {
        cargarPresidentes();
    }

    // ─── Métodos públicos ─────────────────────────────────────────────────────

    /**
     * Devuelve la lista completa de presidentes de México.
     *
     * @return List<Presidente> con todos los presidentes.
     */
    public List<Presidente> obtenerTodos() {
        return presidentes;
    }

    /**
     * Busca un presidente por su ID.
     *
     * @param id identificador del presidente.
     * @return Optional con el presidente si se encuentra, o vacío si no existe.
     */
    public Optional<Presidente> obtenerPorId(int id) {
        return presidentes.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    // ─── Carga de datos ───────────────────────────────────────────────────────

    private void cargarPresidentes() {

        // ── Primer Imperio y primeros gobiernos ─────────────────────────────
        presidentes.add(new Presidente(1,
                "Agustín de", "Iturbide",
                1822, 1823,
                "Independiente",
                "Valladolid (hoy Morelia), Michoacán",
                "Único emperador de México; fue fusilado en 1824 tras regresar al país."));

        presidentes.add(new Presidente(2,
                "Guadalupe", "Victoria",
                1824, 1829,
                "Partido del Progreso",
                "Tamazula, Durango",
                "Primer presidente de la República Mexicana; terminó su mandato constitucional."));

        presidentes.add(new Presidente(3,
                "Vicente", "Guerrero",
                1829, 1829,
                "Yorkinos",
                "Tixtla (hoy Tixtla de Guerrero), Guerrero",
                "Héroe de la Independencia y primer presidente afrodescendiente de México."));

        presidentes.add(new Presidente(4,
                "José María Bocanegra", "",
                1829, 1829,
                "Escoceses",
                "Yahualica, Jalisco",
                "Presidió solo cinco días, uno de los mandatos más cortos de la historia."));

        presidentes.add(new Presidente(5,
                "Pedro Vélez / Lucas Alamán / Luis Quintanar", "(Junta)",
                1829, 1830,
                "Escoceses",
                "Varios estados",
                "Junta provisional que sustituyó a Bocanegra brevemente."));

        presidentes.add(new Presidente(6,
                "Anastasio", "Bustamante",
                1830, 1832,
                "Escoceses/Conservador",
                "Jiquilpan, Michoacán",
                "Ordenó el fusilamiento del presidente Guerrero; gobernó en tres períodos distintos."));

        presidentes.add(new Presidente(7,
                "Melchor", "Múzquiz",
                1832, 1832,
                "Federalista",
                "Santa Rosa de Múzquiz, Coahuila",
                "Gobernó brevemente como presidente interino durante la revolución de 1832."));

        presidentes.add(new Presidente(8,
                "Manuel", "Gómez Pedraza",
                1832, 1833,
                "Yorkinos",
                "Querétaro",
                "Ganó las elecciones de 1828 pero fue despojado del poder; regresó para completar su período."));

        presidentes.add(new Presidente(9,
                "Valentín", "Gómez Farías",
                1833, 1834,
                "Liberal",
                "Guadalajara, Jalisco",
                "Impulsó las Leyes de Reforma; fue vicepresidente que fungió como presidente en múltiples ocasiones."));

        presidentes.add(new Presidente(10,
                "Antonio López de", "Santa Anna",
                1833, 1855,
                "Liberal/Conservador",
                "Jalapa (hoy Xalapa), Veracruz",
                "Presidió México 11 veces en distintos períodos; cedió Texas a EE.UU. y vendió La Mesilla."));

        presidentes.add(new Presidente(11,
                "Miguel", "Barragán",
                1835, 1836,
                "Conservador",
                "Valle del Maíz, San Luis Potosí",
                "Primer presidente en morir en el cargo; falleció de tifus en 1836."));

        presidentes.add(new Presidente(12,
                "José Justo", "Corro",
                1836, 1837,
                "Conservador",
                "Guadalajara, Jalisco",
                "Gobernó interinamente tras la muerte de Barragán."));

        presidentes.add(new Presidente(13,
                "Anastasio", "Bustamante",
                1837, 1841,
                "Conservador",
                "Jiquilpan, Michoacán",
                "Segundo período de gobierno; enfrentó la llamada 'Guerra de los Pasteles' con Francia."));

        presidentes.add(new Presidente(14,
                "Francisco Javier", "Echeverría",
                1841, 1841,
                "Conservador",
                "Xalapa, Veracruz",
                "Presidió solo un mes como interino."));

        presidentes.add(new Presidente(15,
                "Nicolás", "Bravo",
                1842, 1843,
                "Conservador",
                "Chilpancingo, Guerrero",
                "Héroe de la Independencia conocido por perdonar a 800 prisioneros realistas."));

        presidentes.add(new Presidente(16,
                "Valentín", "Canalizo",
                1843, 1844,
                "Santanista",
                "Monterrey, Nuevo León",
                "Fiel aliado de Santa Anna; ejerció la presidencia de forma interina."));

        presidentes.add(new Presidente(17,
                "José Joaquín de", "Herrera",
                1844, 1845,
                "Moderado",
                "Jalapa, Veracruz",
                "Intentó evitar la guerra con EE.UU. por la annexión de Texas."));

        presidentes.add(new Presidente(18,
                "Mariano", "Paredes y Arrillaga",
                1846, 1846,
                "Conservador/Monárquico",
                "Guadalajara, Jalisco",
                "Su gobierno coincidió con el inicio de la intervención estadounidense de 1846."));

        presidentes.add(new Presidente(19,
                "José Mariano", "Salas",
                1846, 1846,
                "Liberal",
                "Ciudad de México",
                "Convocó al Congreso Constituyente que restauró la Constitución de 1824."));

        presidentes.add(new Presidente(20,
                "Pedro María", "Anaya",
                1847, 1848,
                "Moderado",
                "Huichapan, Hidalgo",
                "Defendió el Convento de Churubusco ante el ejército estadounidense."));

        presidentes.add(new Presidente(21,
                "Manuel de la", "Peña y Peña",
                1847, 1848,
                "Moderado",
                "Texcoco, Estado de México",
                "Firmó el Tratado de Guadalupe Hidalgo que cedió la mitad del territorio nacional a EE.UU."));

        presidentes.add(new Presidente(22,
                "José Joaquín de", "Herrera",
                1848, 1851,
                "Moderado",
                "Jalapa, Veracruz",
                "Primer presidente en entregar el poder de forma pacífica a su sucesor electo."));

        presidentes.add(new Presidente(23,
                "Mariano", "Arista",
                1851, 1853,
                "Liberal",
                "San Luis Potosí",
                "Primer general en enfrentar al ejército norteamericano en la frontera; renunció ante la presión política."));

        presidentes.add(new Presidente(24,
                "Juan Bautista", "Ceballos",
                1853, 1853,
                "Moderado",
                "Durango",
                "Presidió solo 25 días antes de disolver el Congreso y renunciar."));

        presidentes.add(new Presidente(25,
                "Manuel María", "Lombardini",
                1853, 1853,
                "Conservador",
                "Ciudad de México",
                "Ejerció brevemente como presidente de facto mientras regresaba Santa Anna."));

        presidentes.add(new Presidente(26,
                "Martín", "Carrera",
                1855, 1855,
                "Conservador",
                "Puebla",
                "Presidió interinamente menos de dos meses."));

        presidentes.add(new Presidente(27,
                "Rómulo", "Díaz de la Vega",
                1855, 1855,
                "Conservador",
                "Ciudad de México",
                "Sustituyó brevemente a Carrera antes de la llegada de los liberales."));

        presidentes.add(new Presidente(28,
                "Juan Álvarez", "",
                1855, 1855,
                "Liberal",
                "Atoyac, Guerrero",
                "Caudillo sureño; su gobierno promulgó la Ley Juárez que abolió los fueros militares y eclesiásticos."));

        presidentes.add(new Presidente(29,
                "Ignacio", "Comonfort",
                1855, 1858,
                "Moderado",
                "Amozoc, Puebla",
                "Promulgó la Constitución de 1857, pero luego se autogolpeó con el Plan de Tacubaya."));

        // ── República Restaurada y Reforma ───────────────────────────────────
        presidentes.add(new Presidente(30,
                "Benito Pablo", "Juárez García",
                1858, 1872,
                "Liberal / PL",
                "San Pablo Guelatao, Oaxaca",
                "Primer presidente indígena de México; promulgó las Leyes de Reforma y resistió el Imperio de Maximiliano."));

        presidentes.add(new Presidente(31,
                "Félix María", "Zuloaga",
                1858, 1859,
                "Conservador",
                "Álamos, Sonora",
                "Presidente del gobierno conservador durante la Guerra de Reforma."));

        presidentes.add(new Presidente(32,
                "Miguel", "Miramón",
                1859, 1860,
                "Conservador",
                "Ciudad de México",
                "El 'Joven Macabeo'; fue fusilado junto a Maximiliano en el Cerro de las Campanas en 1867."));

        presidentes.add(new Presidente(33,
                "Sebastián", "Lerdo de Tejada",
                1872, 1876,
                "Liberal",
                "Tlatlauqui, Puebla",
                "Incorporó las Leyes de Reforma a la Constitución; fue derrocado por Porfirio Díaz."));

        presidentes.add(new Presidente(34,
                "Juan N.", "Méndez",
                1876, 1876,
                "Liberal",
                "Tetela de Ocampo, Puebla",
                "Presidió interinamente mientras Porfirio Díaz consolidaba el poder."));

        // ── Porfiriato ────────────────────────────────────────────────────────
        presidentes.add(new Presidente(35,
                "Porfirio", "Díaz",
                1876, 1911,
                "Liberal / PNP",
                "Oaxaca de Juárez, Oaxaca",
                "Gobernó durante 34 años; su régimen modernizó al país pero generó profunda desigualdad, desembocando en la Revolución."));

        presidentes.add(new Presidente(36,
                "Manuel", "González",
                1880, 1884,
                "Liberal",
                "Matamoros, Tamaulipas",
                "Único período presidencial entre las dos grandes etapas de Díaz; introdujo el ferrocarril al Istmo de Tehuantepec."));

        // ── Revolución Mexicana ───────────────────────────────────────────────
        presidentes.add(new Presidente(37,
                "Francisco León de la", "Barra",
                1911, 1911,
                "Independiente",
                "Querétaro",
                "Presidente interino tras la renuncia de Díaz; organizó las elecciones de 1911."));

        presidentes.add(new Presidente(38,
                "Francisco Ignacio", "Madero González",
                1911, 1913,
                "Partido Antirreeleccionista",
                "Parras de la Fuente, Coahuila",
                "Inició la Revolución Mexicana; fue asesinado durante la 'Decena Trágica' en 1913."));

        presidentes.add(new Presidente(39,
                "Pedro", "Lascuráin",
                1913, 1913,
                "Independiente",
                "Ciudad de México",
                "Presidió solo 45 minutos, el mandato más corto de la historia mundial."));

        presidentes.add(new Presidente(40,
                "Victoriano", "Huerta",
                1913, 1914,
                "Conservador",
                "Colotlán, Jalisco",
                "Usurpador que asesinó a Madero; su gobierno fue reconocido internacionalmente pero rechazado por los revolucionarios."));

        presidentes.add(new Presidente(41,
                "Francisco S.", "Carvajal",
                1914, 1914,
                "Huertista",
                "Campeche",
                "Último presidente del gobierno huertista; negoció la rendición ante los constitucionalistas."));

        presidentes.add(new Presidente(42,
                "Venustiano", "Carranza",
                1914, 1920,
                "Constitucionalista / PLC",
                "Cuatro Ciénegas, Coahuila",
                "Promulgó la Constitución de 1917, vigente hasta hoy; fue asesinado en Tlaxcalaltongo."));

        presidentes.add(new Presidente(43,
                "Eulalio", "Gutiérrez",
                1914, 1915,
                "Convención",
                "Ramos Arizpe, Coahuila",
                "Presidente de la Convención de Aguascalientes; gobernó en medio del caos revolucionario."));

        presidentes.add(new Presidente(44,
                "Roque", "González Garza",
                1915, 1915,
                "Villista",
                "Saltillo, Coahuila",
                "Representante de Villa en la Convención; presidió en un México profundamente dividido."));

        presidentes.add(new Presidente(45,
                "Francisco Lagos", "Cházaro",
                1915, 1915,
                "Convención",
                "San Andrés Tuxtla, Veracruz",
                "Último presidente de la Convención de Aguascalientes."));

        presidentes.add(new Presidente(46,
                "Adolfo de la", "Huerta",
                1920, 1920,
                "PLC",
                "Guaymas, Sonora",
                "Presidió provisionalmente; logró la rendición de Pancho Villa y convocó elecciones libres."));

        // ── Maximato y consolidación ──────────────────────────────────────────
        presidentes.add(new Presidente(47,
                "Álvaro", "Obregón",
                1920, 1924,
                "PLC",
                "Alamos, Sonora",
                "Perdió el brazo derecho en la batalla de Celaya; fue asesinado en 1928 tras ser reelegido."));

        presidentes.add(new Presidente(48,
                "Plutarco Elías", "Calles",
                1924, 1928,
                "PNR",
                "Guaymas, Sonora",
                "Fundó el PNR (antecesor del PRI); su período coincidió con la Guerra Cristera."));

        presidentes.add(new Presidente(49,
                "Emilio", "Portes Gil",
                1928, 1930,
                "PNR",
                "Ciudad Victoria, Tamaulipas",
                "Presidió interinamente; puso fin a la Guerra Cristera y expulsó a Calles del país."));

        presidentes.add(new Presidente(50,
                "Pascual", "Ortiz Rubio",
                1930, 1932,
                "PNR",
                "Morelia, Michoacán",
                "Sufrió un atentado el mismo día de su toma de posesión; renunció presionado por Calles."));

        presidentes.add(new Presidente(51,
                "Abelardo L.", "Rodríguez",
                1932, 1934,
                "PNR",
                "San José de Guaymas, Sonora",
                "Completó el período de Ortiz Rubio; promulgó el salario mínimo."));

        presidentes.add(new Presidente(52,
                "Lázaro", "Cárdenas del Río",
                1934, 1940,
                "PNR / PRM",
                "Jiquilpan, Michoacán",
                "Expropió el petróleo en 1938, creando PEMEX; repartió 18 millones de hectáreas en la reforma agraria."));

        presidentes.add(new Presidente(53,
                "Manuel Ávila", "Camacho",
                1940, 1946,
                "PRM",
                "Teziutlán, Puebla",
                "México declaró guerra al Eje durante su gobierno; envió el Escuadrón 201 a la Segunda Guerra Mundial."));

        // ── Priato clásico ────────────────────────────────────────────────────
        presidentes.add(new Presidente(54,
                "Miguel", "Alemán Valdés",
                1946, 1952,
                "PRI",
                "Sayula, Veracruz",
                "Primer presidente civil del siglo XX; construyó la Ciudad Universitaria y modernizó infraestructura."));

        presidentes.add(new Presidente(55,
                "Adolfo", "Ruiz Cortines",
                1952, 1958,
                "PRI",
                "Veracruz",
                "Concedió el voto a la mujer en 1953; gobernó con austeridad y honestidad reconocidas."));

        presidentes.add(new Presidente(56,
                "Adolfo", "López Mateos",
                1958, 1964,
                "PRI",
                "Atizapán de Zaragoza, Estado de México",
                "Creó la Comisión Nacional de Libros de Texto Gratuitos; recuperó el Chamizal de manos de EE.UU."));

        presidentes.add(new Presidente(57,
                "Gustavo", "Díaz Ordaz",
                1964, 1970,
                "PRI",
                "San Andrés Chalchicomula, Puebla",
                "Su gobierno organizó las Olimpiadas de 1968 pero ordenó la Masacre de Tlatelolco el 2 de octubre."));

        presidentes.add(new Presidente(58,
                "Luis", "Echeverría Álvarez",
                1970, 1976,
                "PRI",
                "Ciudad de México",
                "Promovió el Tercer Mundo y el 'desarrollo compartido'; su sexenio terminó con una devaluación."));

        presidentes.add(new Presidente(59,
                "José", "López Portillo",
                1976, 1982,
                "PRI",
                "Ciudad de México",
                "Nacionalizó la banca en 1982; el boom petrolero y el 'error de diciembre' marcaron su legado."));

        presidentes.add(new Presidente(60,
                "Miguel de la", "Madrid Hurtado",
                1982, 1988,
                "PRI",
                "Colima",
                "Enfrentó la crisis del 85 y los terremotos de Ciudad de México; inició la apertura económica."));

        presidentes.add(new Presidente(61,
                "Carlos", "Salinas de Gortari",
                1988, 1994,
                "PRI",
                "Ciudad de México",
                "Firmó el TLCAN; su gobierno terminó con el levantamiento zapatista y el 'error de diciembre'."));

        presidentes.add(new Presidente(62,
                "Ernesto", "Zedillo Ponce de León",
                1994, 2000,
                "PRI",
                "Ciudad de México",
                "Enfrentó la crisis del peso de 1994; permitió las primeras elecciones verdaderamente competitivas en 2000."));

        // ── Alternancia ───────────────────────────────────────────────────────
        presidentes.add(new Presidente(63,
                "Vicente", "Fox Quesada",
                2000, 2006,
                "PAN",
                "México D.F. (criado en Guanajuato)",
                "Primer presidente no priista en 71 años; su llegada marcó la alternancia democrática en México."));

        presidentes.add(new Presidente(64,
                "Felipe de Jesús", "Calderón Hinojosa",
                2006, 2012,
                "PAN",
                "Morelia, Michoacán",
                "Declaró la guerra al narcotráfico el primer día de su mandato; el conflicto dejó miles de muertos."));

        presidentes.add(new Presidente(65,
                "Enrique", "Peña Nieto",
                2012, 2018,
                "PRI",
                "Atlacomulco, Estado de México",
                "Impulsó las reformas estructurales incluyendo la energética; su gobierno fue marcado por escándalos de corrupción."));

        presidentes.add(new Presidente(66,
                "Andrés Manuel", "López Obrador",
                2018, 2024,
                "MORENA",
                "Tepetitán, Tabasco",
                "Primer presidente de izquierda del siglo XXI; promovió la '4T' (Cuarta Transformación) e inició el Tren Maya."));

        presidentes.add(new Presidente(67,
                "Claudia", "Sheinbaum Pardo",
                2024, 2030,
                "MORENA",
                "Ciudad de México",
                "Primera mujer presidenta de México; científica con doctorado en ingeniería energética."));
    }
}
