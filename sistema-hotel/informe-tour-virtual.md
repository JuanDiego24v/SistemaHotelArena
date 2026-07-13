Informe rápido para el front end
Módulo: Tour Virtual (/api/v1/tour/**)
A continuación se describen los endpoints expuestos por los tres controllers del back end. Todos devuelven JSON y usan códigos HTTP estándar (200, 201, 204, 400, 404, 500).
________________________________________
1️⃣ EscenaTourController
Ruta base: /api/v1/tour/escenas
Acción	Método	URL	Cuerpo de solicitud (EscenaTourRequest)	Respuesta (EscenaTourResponse)
Crear escena	POST	/api/v1/tour/escenas	json { "nombre": "string", "descripcion": "string", "activa": true, "piso": 1 }	201 Created → json { "id": 12, "nombre": "...", "descripcion": "...", "activa": true, "piso": 1 }
Actualizar escena	PUT	/api/v1/tour/escenas/{id}	Igual que create (todos los campos)	200 OK → escena actualizada (misma estructura que arriba)
Eliminar escena	DELETE	/api/v1/tour/escenas/{id}	—	204 No Content
Listar todas	GET	/api/v1/tour/escenas	—	200 OK → json [ { "id":1,… }, { "id":2,… } ]
Obtener por id	GET	/api/v1/tour/escenas/{id}	—	200 OK → un solo objeto EscenaTourResponse
Uso típico desde Angular
ts
// listado
this.http.get<EscenaTourResponse[]>('/api/v1/tour/escenas')
  .subscribe(list => this.escenas = list);
// crear
const nueva: EscenaTourRequest = { nombre, descripcion, activa:true, piso };
this.http.post<EscenaTourResponse>('/api/v1/tour/escenas', nueva)
  .subscribe(res => console.log('creada', res));
________________________________________
2️⃣ HotspotTourController
Ruta base: /api/v1/tour/hotspots
Acción	Método	URL	Cuerpo de solicitud (HotspotTourRequest)	Respuesta (HotspotTourResponse)
Crear hotspot	POST	/api/v1/tour/hotspots	json { "idEscenaOrigen": 5, "idEscenaDestino": 7, "tipo": "scene" /* u otro */ , "texto": "Ir a Recepción", "pitch": 0, "yaw": 0 }	201 Created → objeto HotspotTourResponse con su id.
Eliminar hotspot	DELETE	/api/v1/tour/hotspots/{id}	—	204 No Content
Listar hotspots de una escena	GET	/api/v1/tour/hotspots/escena/{idEscena}	—	200 OK → json [ { "id":3, … }, … ]
Uso típico desde Angular
ts
// hotspots de la escena actual
this.http.get<HotspotTourResponse[]>(`/api/v1/tour/hotspots/escena/${escenaId}`)
  .subscribe(hs => this.hotspots = hs);
________________________________________
3️⃣ TourController
Ruta base: /api/v1/tour
Acción	Método	URL	Cuerpo	Respuesta
Obtener recorrido completo	GET	/api/v1/tour	—	200 OK → lista ordenada de EscenaTourResponse (el back end ya los devuelve ordenados por piso).
Uso típico desde Angular
ts
this.http.get<EscenaTourResponse[]>('/api/v1/tour')
  .subscribe(recorrido => this.recorrido = recorrido);
________________________________________
Puntos a tener en cuenta
Tema	Detalle
Base URL	En desarrollo se sirve en http://localhost:4200/ (proxy Angular → http://localhost:8080/). Asegúrate de que el proxy.conf.json reenvíe /api/** al back end.
Formato	Todas las peticiones y respuestas son JSON (Content Type: application/json).
Código HTTP	201 → recurso creado, 204 → borrado sin cuerpo, 200 → operación exitosa, 400/404/500 según error.
CORS	El proyecto ya habilita CORS globalmente; no necesitas configurarlo en Angular.
Autenticación	No hay seguridad en los endpoints mostrados; si en el futuro se añade JWT, simplemente agrega el encabezado Authorization: Bearer <token> a las llamadas.
Orden del recorrido	El método GET /api/v1/tour ya devuelve las escenas ordenadas por piso (según la corrección en TourService). No es necesario ordenar en el cliente.
________________________________________
Resumen rápido:
•	Escenas → CRUD completo en /api/v1/tour/escenas.
•	Hotspots → crear/eliminar y listar por escena en /api/v1/tour/hotspots.
•	Recorrido completo → lista de escenas en /api/v1/tour.
