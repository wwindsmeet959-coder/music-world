.class public final Lh3/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Lh3/d;


# static fields
.field public static final D:Ljava/util/List;

.field public static final E:Ljava/util/List;


# instance fields
.field public final A:I

.field public final B:I

.field public final C:Lk3/d;

.field public final d:Lh1/m;

.field public final e:LA/G;

.field public final f:Ljava/util/List;

.field public final g:Ljava/util/List;

.field public final h:Landroidx/media3/extractor/metadata/id3/a;

.field public final i:Z

.field public final j:Lh3/b;

.field public final k:Z

.field public final l:Z

.field public final m:Lh3/b;

.field public final n:Lh3/b;

.field public final o:Ljava/net/ProxySelector;

.field public final p:Lh3/b;

.field public final q:Ljavax/net/SocketFactory;

.field public final r:Ljavax/net/ssl/SSLSocketFactory;

.field public final s:Ljavax/net/ssl/X509TrustManager;

.field public final t:Ljava/util/List;

.field public final u:Ljava/util/List;

.field public final v:Lt3/c;

.field public final w:Lh3/f;

.field public final x:Ld1/S;

.field public final y:I

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lh3/t;->h:Lh3/t;

    sget-object v1, Lh3/t;->f:Lh3/t;

    filled-new-array {v0, v1}, [Lh3/t;

    move-result-object v0

    invoke-static {v0}, Li3/b;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lh3/s;->D:Ljava/util/List;

    sget-object v0, Lh3/j;->e:Lh3/j;

    sget-object v1, Lh3/j;->f:Lh3/j;

    filled-new-array {v0, v1}, [Lh3/j;

    move-result-object v0

    invoke-static {v0}, Li3/b;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lh3/s;->E:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lh3/r;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lh3/r;->a:Lh1/m;

    iput-object v0, p0, Lh3/s;->d:Lh1/m;

    iget-object v0, p1, Lh3/r;->b:LA/G;

    iput-object v0, p0, Lh3/s;->e:LA/G;

    iget-object v0, p1, Lh3/r;->c:Ljava/util/ArrayList;

    invoke-static {v0}, Li3/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lh3/s;->f:Ljava/util/List;

    iget-object v0, p1, Lh3/r;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Li3/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lh3/s;->g:Ljava/util/List;

    iget-object v0, p1, Lh3/r;->e:Landroidx/media3/extractor/metadata/id3/a;

    iput-object v0, p0, Lh3/s;->h:Landroidx/media3/extractor/metadata/id3/a;

    iget-boolean v0, p1, Lh3/r;->f:Z

    iput-boolean v0, p0, Lh3/s;->i:Z

    iget-object v0, p1, Lh3/r;->g:Lh3/b;

    iput-object v0, p0, Lh3/s;->j:Lh3/b;

    iget-boolean v0, p1, Lh3/r;->h:Z

    iput-boolean v0, p0, Lh3/s;->k:Z

    iget-boolean v0, p1, Lh3/r;->i:Z

    iput-boolean v0, p0, Lh3/s;->l:Z

    iget-object v0, p1, Lh3/r;->j:Lh3/b;

    iput-object v0, p0, Lh3/s;->m:Lh3/b;

    iget-object v0, p1, Lh3/r;->k:Lh3/b;

    iput-object v0, p0, Lh3/s;->n:Lh3/b;

    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lr3/a;->a:Lr3/a;

    :cond_0
    iput-object v0, p0, Lh3/s;->o:Ljava/net/ProxySelector;

    iget-object v0, p1, Lh3/r;->l:Lh3/b;

    iput-object v0, p0, Lh3/s;->p:Lh3/b;

    iget-object v0, p1, Lh3/r;->m:Ljavax/net/SocketFactory;

    iput-object v0, p0, Lh3/s;->q:Ljavax/net/SocketFactory;

    iget-object v0, p1, Lh3/r;->n:Ljava/util/List;

    iput-object v0, p0, Lh3/s;->t:Ljava/util/List;

    iget-object v1, p1, Lh3/r;->o:Ljava/util/List;

    iput-object v1, p0, Lh3/s;->u:Ljava/util/List;

    iget-object v1, p1, Lh3/r;->p:Lt3/c;

    iput-object v1, p0, Lh3/s;->v:Lt3/c;

    iget v1, p1, Lh3/r;->r:I

    iput v1, p0, Lh3/s;->y:I

    iget v1, p1, Lh3/r;->s:I

    iput v1, p0, Lh3/s;->z:I

    iget v1, p1, Lh3/r;->t:I

    iput v1, p0, Lh3/s;->A:I

    iget v1, p1, Lh3/r;->u:I

    iput v1, p0, Lh3/s;->B:I

    new-instance v1, Lk3/d;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lk3/d;-><init>(I)V

    iput-object v1, p0, Lh3/s;->C:Lk3/d;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh3/j;

    iget-boolean v2, v2, Lh3/j;->a:Z

    if-eqz v2, :cond_2

    sget-object v0, Lp3/n;->a:Lp3/n;

    sget-object v0, Lp3/n;->a:Lp3/n;

    invoke-virtual {v0}, Lp3/n;->m()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, Lh3/s;->s:Ljavax/net/ssl/X509TrustManager;

    sget-object v2, Lp3/n;->a:Lp3/n;

    invoke-virtual {v2, v0}, Lp3/n;->l(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v2

    iput-object v2, p0, Lh3/s;->r:Ljavax/net/ssl/SSLSocketFactory;

    sget-object v2, Lp3/n;->a:Lp3/n;

    invoke-virtual {v2, v0}, Lp3/n;->b(Ljavax/net/ssl/X509TrustManager;)Ld1/S;

    move-result-object v0

    iput-object v0, p0, Lh3/s;->x:Ld1/S;

    iget-object p1, p1, Lh3/r;->q:Lh3/f;

    iget-object v2, p1, Lh3/f;->b:Ld1/S;

    invoke-static {v2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    new-instance v2, Lh3/f;

    iget-object p1, p1, Lh3/f;->a:Ljava/util/Set;

    invoke-direct {v2, p1, v0}, Lh3/f;-><init>(Ljava/util/Set;Ld1/S;)V

    move-object p1, v2

    :goto_0
    iput-object p1, p0, Lh3/s;->w:Lh3/f;

    goto :goto_2

    :cond_4
    :goto_1
    iput-object v1, p0, Lh3/s;->r:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v1, p0, Lh3/s;->x:Ld1/S;

    iput-object v1, p0, Lh3/s;->s:Ljavax/net/ssl/X509TrustManager;

    sget-object p1, Lh3/f;->c:Lh3/f;

    iput-object p1, p0, Lh3/s;->w:Lh3/f;

    :goto_2
    iget-object p1, p0, Lh3/s;->f:Ljava/util/List;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    iget-object p1, p0, Lh3/s;->g:Ljava/util/List;

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    iget-object p1, p0, Lh3/s;->s:Ljavax/net/ssl/X509TrustManager;

    iget-object v0, p0, Lh3/s;->x:Ld1/S;

    iget-object v1, p0, Lh3/s;->r:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v2, p0, Lh3/s;->t:Ljava/util/List;

    if-eqz v2, :cond_5

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh3/j;

    iget-boolean v3, v3, Lh3/j;->a:Z

    if-eqz v3, :cond_6

    if-eqz v1, :cond_9

    if-eqz v0, :cond_8

    if-eqz p1, :cond_7

    goto :goto_4

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "x509TrustManager == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "certificateChainCleaner == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "sslSocketFactory == null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    :goto_3
    const-string v2, "Check failed."

    if-nez v1, :cond_e

    if-nez v0, :cond_d

    if-nez p1, :cond_c

    iget-object p1, p0, Lh3/s;->w:Lh3/f;

    sget-object v0, Lh3/f;->c:Lh3/f;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    :goto_4
    return-void

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Null network interceptor: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Null interceptor: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a(Lh3/u;)Ll3/h;
    .locals 1

    const-string v0, "request"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ll3/h;

    invoke-direct {v0, p0, p1}, Ll3/h;-><init>(Lh3/s;Lh3/u;)V

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
