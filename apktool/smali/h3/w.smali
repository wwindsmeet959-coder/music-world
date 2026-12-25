.class public final Lh3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final d:Lh3/u;

.field public final e:Lh3/t;

.field public final f:Ljava/lang/String;

.field public final g:I

.field public final h:Lh3/l;

.field public final i:Lh3/m;

.field public final j:LH1/n;

.field public final k:Lh3/w;

.field public final l:Lh3/w;

.field public final m:Lh3/w;

.field public final n:J

.field public final o:J

.field public final p:LF/F;

.field public q:Lh3/c;


# direct methods
.method public constructor <init>(Lh3/u;Lh3/t;Ljava/lang/String;ILh3/l;Lh3/m;LH1/n;Lh3/w;Lh3/w;Lh3/w;JJLF/F;)V
    .locals 5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    const-string v4, "request"

    invoke-static {v4, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "protocol"

    invoke-static {v4, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "message"

    invoke-static {v4, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lh3/w;->d:Lh3/u;

    iput-object v2, v0, Lh3/w;->e:Lh3/t;

    iput-object v3, v0, Lh3/w;->f:Ljava/lang/String;

    move v1, p4

    iput v1, v0, Lh3/w;->g:I

    move-object v1, p5

    iput-object v1, v0, Lh3/w;->h:Lh3/l;

    move-object v1, p6

    iput-object v1, v0, Lh3/w;->i:Lh3/m;

    move-object v1, p7

    iput-object v1, v0, Lh3/w;->j:LH1/n;

    move-object v1, p8

    iput-object v1, v0, Lh3/w;->k:Lh3/w;

    move-object v1, p9

    iput-object v1, v0, Lh3/w;->l:Lh3/w;

    move-object v1, p10

    iput-object v1, v0, Lh3/w;->m:Lh3/w;

    move-wide/from16 v1, p11

    iput-wide v1, v0, Lh3/w;->n:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, Lh3/w;->o:J

    move-object/from16 v1, p15

    iput-object v1, v0, Lh3/w;->p:LF/F;

    return-void
.end method

.method public static b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, Lh3/w;->i:Lh3/m;

    invoke-virtual {p0, p1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    :cond_0
    return-object p0
.end method


# virtual methods
.method public final c()Z
    .locals 3

    const/16 v0, 0xc8

    const/4 v1, 0x0

    iget v2, p0, Lh3/w;->g:I

    if-gt v0, v2, :cond_0

    const/16 v0, 0x12c

    if-ge v2, v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, Lh3/w;->j:LH1/n;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LH1/n;->close()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "response is not eligible for a body and must not be closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f()Lh3/v;
    .locals 3

    new-instance v0, Lh3/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, Lh3/w;->d:Lh3/u;

    iput-object v1, v0, Lh3/v;->a:Lh3/u;

    iget-object v1, p0, Lh3/w;->e:Lh3/t;

    iput-object v1, v0, Lh3/v;->b:Lh3/t;

    iget v1, p0, Lh3/w;->g:I

    iput v1, v0, Lh3/v;->c:I

    iget-object v1, p0, Lh3/w;->f:Ljava/lang/String;

    iput-object v1, v0, Lh3/v;->d:Ljava/lang/String;

    iget-object v1, p0, Lh3/w;->h:Lh3/l;

    iput-object v1, v0, Lh3/v;->e:Lh3/l;

    iget-object v1, p0, Lh3/w;->i:Lh3/m;

    invoke-virtual {v1}, Lh3/m;->h()LE2/z;

    move-result-object v1

    iput-object v1, v0, Lh3/v;->f:LE2/z;

    iget-object v1, p0, Lh3/w;->j:LH1/n;

    iput-object v1, v0, Lh3/v;->g:LH1/n;

    iget-object v1, p0, Lh3/w;->k:Lh3/w;

    iput-object v1, v0, Lh3/v;->h:Lh3/w;

    iget-object v1, p0, Lh3/w;->l:Lh3/w;

    iput-object v1, v0, Lh3/v;->i:Lh3/w;

    iget-object v1, p0, Lh3/w;->m:Lh3/w;

    iput-object v1, v0, Lh3/v;->j:Lh3/w;

    iget-wide v1, p0, Lh3/w;->n:J

    iput-wide v1, v0, Lh3/v;->k:J

    iget-wide v1, p0, Lh3/w;->o:J

    iput-wide v1, v0, Lh3/v;->l:J

    iget-object v1, p0, Lh3/w;->p:LF/F;

    iput-object v1, v0, Lh3/v;->m:LF/F;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Response{protocol="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lh3/w;->e:Lh3/t;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", code="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lh3/w;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lh3/w;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lh3/w;->d:Lh3/u;

    iget-object v1, v1, Lh3/u;->a:Lh3/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
