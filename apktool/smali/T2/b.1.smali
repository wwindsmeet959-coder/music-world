.class public final LT2/b;
.super LU2/g;
.source "SourceFile"


# instance fields
.field public final g:Lh1/s;


# direct methods
.method public constructor <init>(Lh1/s;Lu2/i;ILS2/a;)V
    .locals 0

    invoke-direct {p0, p2, p3, p4}, LU2/g;-><init>(Lu2/i;ILS2/a;)V

    iput-object p1, p0, LT2/b;->g:Lh1/s;

    return-void
.end method


# virtual methods
.method public final a(LS2/r;LU2/f;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LT2/b;->g:Lh1/s;

    invoke-virtual {v0, p1, p2}, Lh1/s;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    :goto_0
    return-object p1
.end method

.method public final b(Lu2/i;ILS2/a;)LU2/g;
    .locals 2

    new-instance v0, LT2/b;

    iget-object v1, p0, LT2/b;->g:Lh1/s;

    invoke-direct {v0, v1, p1, p2, p3}, LT2/b;-><init>(Lh1/s;Lu2/i;ILS2/a;)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "block["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LT2/b;->g:Lh1/s;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "] -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, LU2/g;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
