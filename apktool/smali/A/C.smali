.class public final LA/C;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements Lu0/p;
.implements Lu0/m;


# instance fields
.field public q:LA/h;

.field public r:Ly/b0;

.field public s:LC/X;

.field public final t:LJ/j0;


# direct methods
.method public constructor <init>(LA/h;Ly/b0;LC/X;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, LA/C;->q:LA/h;

    iput-object p2, p0, LA/C;->r:Ly/b0;

    iput-object p3, p0, LA/C;->s:LC/X;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LA/C;->t:LJ/j0;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 2

    iget-object v0, p0, LA/C;->q:LA/h;

    iget-object v1, v0, LA/h;->a:LA/C;

    if-nez v1, :cond_0

    iput-object p0, v0, LA/h;->a:LA/C;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Expected textInputModifierNode to be null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final B0()V
    .locals 1

    iget-object v0, p0, LA/C;->q:LA/h;

    invoke-virtual {v0, p0}, LA/h;->k(LA/C;)V

    return-void
.end method

.method public final h(Lu0/Z;)V
    .locals 1

    iget-object v0, p0, LA/C;->t:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
