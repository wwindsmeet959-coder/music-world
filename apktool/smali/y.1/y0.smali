.class public final Ly/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/o0;


# instance fields
.field public final synthetic a:Lr/o0;

.field public final b:LJ/G;

.field public final c:LJ/G;


# direct methods
.method public constructor <init>(Lr/o0;Ly/B0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/y0;->a:Lr/o0;

    new-instance p1, Ly/x0;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, Ly/x0;-><init>(Ly/B0;I)V

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    iput-object p1, p0, Ly/y0;->b:LJ/G;

    new-instance p1, Ly/x0;

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, Ly/x0;-><init>(Ly/B0;I)V

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    iput-object p1, p0, Ly/y0;->c:LJ/G;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Ly/y0;->c:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ly/y0;->a:Lr/o0;

    invoke-interface {v0, p1, p2, p3}, Lr/o0;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Ly/y0;->a:Lr/o0;

    invoke-interface {v0}, Lr/o0;->c()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, Ly/y0;->b:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, Ly/y0;->a:Lr/o0;

    invoke-interface {v0, p1}, Lr/o0;->e(F)F

    move-result p1

    return p1
.end method
