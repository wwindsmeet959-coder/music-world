.class public final Lh3/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lh3/u;

.field public b:Lh3/t;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Lh3/l;

.field public f:LE2/z;

.field public g:LH1/n;

.field public h:Lh3/w;

.field public i:Lh3/w;

.field public j:Lh3/w;

.field public k:J

.field public l:J

.field public m:LF/F;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lh3/v;->c:I

    new-instance v0, LE2/z;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LE2/z;-><init>(IZ)V

    iput-object v0, p0, Lh3/v;->f:LE2/z;

    return-void
.end method

.method public static b(Lh3/w;Ljava/lang/String;)V
    .locals 1

    if-eqz p0, :cond_4

    iget-object v0, p0, Lh3/w;->j:LH1/n;

    if-nez v0, :cond_3

    iget-object v0, p0, Lh3/w;->k:Lh3/w;

    if-nez v0, :cond_2

    iget-object v0, p0, Lh3/w;->l:Lh3/w;

    if-nez v0, :cond_1

    iget-object p0, p0, Lh3/w;->m:Lh3/w;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const-string p0, ".priorResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const-string p0, ".cacheResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    const-string p0, ".networkResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    const-string p0, ".body != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public final a()Lh3/w;
    .locals 18

    move-object/from16 v0, p0

    iget v5, v0, Lh3/v;->c:I

    if-ltz v5, :cond_3

    iget-object v2, v0, Lh3/v;->a:Lh3/u;

    if-eqz v2, :cond_2

    iget-object v3, v0, Lh3/v;->b:Lh3/t;

    if-eqz v3, :cond_1

    iget-object v4, v0, Lh3/v;->d:Ljava/lang/String;

    if-eqz v4, :cond_0

    iget-object v6, v0, Lh3/v;->e:Lh3/l;

    iget-object v1, v0, Lh3/v;->f:LE2/z;

    invoke-virtual {v1}, LE2/z;->e()Lh3/m;

    move-result-object v7

    iget-object v8, v0, Lh3/v;->g:LH1/n;

    iget-object v9, v0, Lh3/v;->h:Lh3/w;

    iget-object v10, v0, Lh3/v;->i:Lh3/w;

    iget-object v11, v0, Lh3/v;->j:Lh3/w;

    iget-wide v12, v0, Lh3/v;->k:J

    iget-wide v14, v0, Lh3/v;->l:J

    iget-object v1, v0, Lh3/v;->m:LF/F;

    new-instance v17, Lh3/w;

    move-object/from16 v16, v1

    move-object/from16 v1, v17

    invoke-direct/range {v1 .. v16}, Lh3/w;-><init>(Lh3/u;Lh3/t;Ljava/lang/String;ILh3/l;Lh3/m;LH1/n;Lh3/w;Lh3/w;Lh3/w;JJLF/F;)V

    return-object v17

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "message == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "protocol == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "request == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "code < 0: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, Lh3/v;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
.end method
