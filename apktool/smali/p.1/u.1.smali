.class public final Lp/u;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LB0/f;

.field public final synthetic h:LD2/a;


# direct methods
.method public constructor <init>(ZLjava/lang/String;LB0/f;LD2/a;)V
    .locals 0

    iput-boolean p1, p0, Lp/u;->e:Z

    iput-object p2, p0, Lp/u;->f:Ljava/lang/String;

    iput-object p3, p0, Lp/u;->g:LB0/f;

    iput-object p4, p0, Lp/u;->h:LD2/a;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p1, -0x2d10e1f7

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    sget-object p1, Landroidx/compose/foundation/d;->a:LJ/Y0;

    invoke-virtual {p2, p1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Lp/Z;

    instance-of p1, v2, Lp/e0;

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    const p1, 0x24c8cff8

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const/4 p1, 0x0

    :goto_0
    move-object v1, p1

    goto :goto_1

    :cond_0
    const p1, 0x24ca75bd

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p1, v0, :cond_1

    new-instance p1, Ls/i;

    invoke-direct {p1}, Ls/i;-><init>()V

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, Ls/i;

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    goto :goto_0

    :goto_1
    sget-object v0, LV/n;->a:LV/n;

    iget-object v5, p0, Lp/u;->g:LB0/f;

    iget-object v6, p0, Lp/u;->h:LD2/a;

    iget-boolean v3, p0, Lp/u;->e:Z

    iget-object v4, p0, Lp/u;->f:Ljava/lang/String;

    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/a;->d(LV/q;Ls/i;Lp/Z;ZLjava/lang/String;LB0/f;LD2/a;)LV/q;

    move-result-object p1

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1
.end method
