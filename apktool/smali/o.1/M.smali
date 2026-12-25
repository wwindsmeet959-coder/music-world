.class public final Lo/M;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LJ/j0;

.field public final b:LJ/j0;

.field public final c:LJ/j0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Lo/M;->a:LJ/j0;

    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, Lo/M;->b:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/M;->c:LJ/j0;

    return-void
.end method
