package ar.edu.unrn.seminario.dto;

import java.util.Date;
import java.util.List;

    
    public class PedidoDonacionDTO {
        private int dniDonante;
        private Date fechaEmision;
        private boolean needVehiculoDeCarga;
        private List<DonacionDTO> donaciones;
        private int nroPedido;

        // Constructor completo
        public PedidoDonacionDTO(){}
        
        public PedidoDonacionDTO(int dniDonante , Date fechaEmision, boolean needVehiculoDeCarga,
                                 List<DonacionDTO> donaciones) {
            this.dniDonante = dniDonante ;
            this.fechaEmision = fechaEmision;
            this.needVehiculoDeCarga = needVehiculoDeCarga;
            this.donaciones = donaciones;
        }

        
        public PedidoDonacionDTO(int nroPedido, Date fechaEmision) {
            this.nroPedido = nroPedido;
            this.fechaEmision = fechaEmision;
        }

        // Getters y setters
        public int getdniDonante() {
            return dniDonante ;
        }

        public void setdniDonante(int dniDonante ) {
            this.dniDonante = dniDonante ;
        }

        public Date getFechaEmision() {
            return fechaEmision;
        }

        public void setFechaEmision(Date fechaEmision) {
            this.fechaEmision = fechaEmision;
        }

        public boolean isNeedVehiculoDeCarga() {
            return needVehiculoDeCarga;
        }

        public void setNeedVehiculoDeCarga(boolean needVehiculoDeCarga) {
            this.needVehiculoDeCarga = needVehiculoDeCarga;
        }

        public List<DonacionDTO> getDonaciones() {
            return donaciones;
        }

        public void setDonaciones(List<DonacionDTO> donaciones) {
            this.donaciones = donaciones;
        }

        public int getNroPedido() {
            return nroPedido;
        }

        public void setNroPedido(int nroPedido) {
            this.nroPedido = nroPedido;
        }
        @Override
        public String toString() {
            return "Pedido n: " + nroPedido + " del donante con dni: " + dniDonante;
        }


   }