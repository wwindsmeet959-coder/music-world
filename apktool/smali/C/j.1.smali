.class public final LC/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:LD2/a;

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(LD2/a;Z)V
    .locals 0

    iput-object p1, p0, LC/j;->e:LD2/a;

    iput-boolean p2, p0, LC/j;->f:Z

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p3, -0xbba9706

    invoke-virtual {p2, p3}, LJ/p;->V(I)V

    sget-object p3, LC/i0;->a:LJ/z;

    invoke-virtual {p2, p3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LC/h0;

    iget-wide v0, p3, LC/h0;->a:J

    invoke-virtual {p2, v0, v1}, LJ/p;->f(J)Z

    move-result p3

    iget-object v2, p0, LC/j;->e:LD2/a;

    invoke-virtual {p2, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr p3, v3

    iget-boolean v3, p0, LC/j;->f:Z

    invoke-virtual {p2, v3}, LJ/p;->h(Z)Z

    move-result v4

    or-int/2addr p3, v4

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez p3, :cond_0

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne v4, p3, :cond_1

    :cond_0
    new-instance v4, LC/i;

    invoke-direct {v4, v0, v1, v2, v3}, LC/i;-><init>(JLD2/a;Z)V

    invoke-virtual {p2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v4, LD2/c;

    invoke-static {p1, v4}, Landroidx/compose/ui/draw/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1
.end method
