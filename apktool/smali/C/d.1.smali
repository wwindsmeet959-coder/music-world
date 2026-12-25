.class public final LC/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Lv0/N0;

.field public final synthetic f:J

.field public final synthetic g:Z

.field public final synthetic h:LV/q;

.field public final synthetic i:LC/n;


# direct methods
.method public constructor <init>(Lv0/N0;JZLV/q;LC/n;)V
    .locals 0

    iput-object p1, p0, LC/d;->e:Lv0/N0;

    iput-wide p2, p0, LC/d;->f:J

    iput-boolean p4, p0, LC/d;->g:Z

    iput-object p5, p0, LC/d;->h:LV/q;

    iput-object p6, p0, LC/d;->i:LC/n;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p2, Lv0/f0;->q:LJ/Y0;

    iget-object v0, p0, LC/d;->e:Lv0/N0;

    invoke-virtual {p2, v0}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object p2

    new-instance v6, LC/c;

    iget-object v4, p0, LC/d;->h:LV/q;

    iget-object v5, p0, LC/d;->i:LC/n;

    iget-wide v1, p0, LC/d;->f:J

    iget-boolean v3, p0, LC/d;->g:Z

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LC/c;-><init>(JZLV/q;LC/n;)V

    const v0, -0x5505aa6f

    invoke-static {v0, v6, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {p2, v0, p1, v1}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
