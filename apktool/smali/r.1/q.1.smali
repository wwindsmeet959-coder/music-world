.class public final Lr/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/o0;


# instance fields
.field public final a:LE2/m;

.field public final b:Lr/p;

.field public final c:Lp/m0;

.field public final d:LJ/j0;

.field public final e:LJ/j0;

.field public final f:LJ/j0;


# direct methods
.method public constructor <init>(LD2/c;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LE2/m;

    iput-object p1, p0, Lr/q;->a:LE2/m;

    new-instance p1, Lr/p;

    invoke-direct {p1, p0}, Lr/p;-><init>(Lr/q;)V

    iput-object p1, p0, Lr/q;->b:Lr/p;

    new-instance p1, Lp/m0;

    invoke-direct {p1}, Lp/m0;-><init>()V

    iput-object p1, p0, Lr/q;->c:Lp/m0;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, Lr/q;->d:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, Lr/q;->e:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lr/q;->f:LJ/j0;

    return-void
.end method


# virtual methods
.method public final b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lr/o;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Lr/o;-><init>(Lr/q;Lp/j0;LD2/e;Lu2/d;)V

    invoke-static {v0, p3}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lr/q;->d:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object v0, p0, Lr/q;->a:LE2/m;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    return p1
.end method
