.class public final Landroidx/compose/foundation/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Lp/Z;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LB0/f;

.field public final synthetic i:LD2/a;


# direct methods
.method public constructor <init>(Lp/Z;ZLjava/lang/String;LB0/f;LD2/a;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/foundation/b;->e:Lp/Z;

    iput-boolean p2, p0, Landroidx/compose/foundation/b;->f:Z

    iput-object p3, p0, Landroidx/compose/foundation/b;->g:Ljava/lang/String;

    iput-object p4, p0, Landroidx/compose/foundation/b;->h:LB0/f;

    iput-object p5, p0, Landroidx/compose/foundation/b;->i:LD2/a;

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

    const p1, -0x5af0b3b9

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne p1, p3, :cond_0

    new-instance p1, Ls/i;

    invoke-direct {p1}, Ls/i;-><init>()V

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    move-object v1, p1

    check-cast v1, Ls/i;

    iget-object p1, p0, Landroidx/compose/foundation/b;->e:Lp/Z;

    invoke-static {v1, p1}, Landroidx/compose/foundation/d;->a(Ls/i;Lp/Z;)LV/q;

    move-result-object p1

    new-instance p3, Landroidx/compose/foundation/ClickableElement;

    iget-boolean v3, p0, Landroidx/compose/foundation/b;->f:Z

    iget-object v6, p0, Landroidx/compose/foundation/b;->i:LD2/a;

    const/4 v2, 0x0

    iget-object v4, p0, Landroidx/compose/foundation/b;->g:Ljava/lang/String;

    iget-object v5, p0, Landroidx/compose/foundation/b;->h:LB0/f;

    move-object v0, p3

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/ClickableElement;-><init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    invoke-interface {p1, p3}, LV/q;->c(LV/q;)LV/q;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1
.end method
