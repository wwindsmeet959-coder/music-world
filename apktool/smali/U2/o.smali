.class public final LU2/o;
.super LU2/i;
.source "SourceFile"


# instance fields
.field public final h:Lw2/i;


# direct methods
.method public constructor <init>(LD2/f;LT2/f;Lu2/i;ILS2/a;)V
    .locals 0

    invoke-direct {p0, p4, p5, p2, p3}, LU2/i;-><init>(ILS2/a;LT2/f;Lu2/i;)V

    check-cast p1, Lw2/i;

    iput-object p1, p0, LU2/o;->h:Lw2/i;

    return-void
.end method


# virtual methods
.method public final b(Lu2/i;ILS2/a;)LU2/g;
    .locals 7

    new-instance v6, LU2/o;

    iget-object v1, p0, LU2/o;->h:Lw2/i;

    iget-object v2, p0, LU2/i;->g:LT2/f;

    move-object v0, v6

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, LU2/o;-><init>(LD2/f;LT2/f;Lu2/i;ILS2/a;)V

    return-object v6
.end method

.method public final d(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LU2/n;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LU2/n;-><init>(LU2/o;LT2/g;Lu2/d;)V

    invoke-static {v0, p2}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
