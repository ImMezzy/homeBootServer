package rut.home.tournaments.services.exceptions;

public class TournamentAlreadyExistsException extends RuntimeException
{
    public TournamentAlreadyExistsException()
    { super("Турнир с таким названием уже существует"); }
}
