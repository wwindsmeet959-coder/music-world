.class public final Lh3/r;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lh1/m;

.field public final b:LA/G;

.field public final c:Ljava/util/ArrayList;

.field public final d:Ljava/util/ArrayList;

.field public final e:Landroidx/media3/extractor/metadata/id3/a;

.field public f:Z

.field public final g:Lh3/b;

.field public final h:Z

.field public final i:Z

.field public final j:Lh3/b;

.field public final k:Lh3/b;

.field public final l:Lh3/b;

.field public final m:Ljavax/net/SocketFactory;

.field public final n:Ljava/util/List;

.field public final o:Ljava/util/List;

.field public final p:Lt3/c;

.field public final q:Lh3/f;

.field public r:I

.field public s:I

.field public t:I

.field public u:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lh1/m;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/ArrayDeque;

    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v1, v0, Lh1/m;->e:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayDeque;

    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayDeque;

    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v1, v0, Lh1/m;->g:Ljava/lang/Object;

    iput-object v0, p0, Lh3/r;->a:Lh1/m;

    new-instance v0, LA/G;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LA/G;-><init>(I)V

    iput-object v0, p0, Lh3/r;->b:LA/G;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lh3/r;->c:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lh3/r;->d:Ljava/util/ArrayList;

    new-instance v0, Landroidx/media3/extractor/metadata/id3/a;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Landroidx/media3/extractor/metadata/id3/a;-><init>(I)V

    iput-object v0, p0, Lh3/r;->e:Landroidx/media3/extractor/metadata/id3/a;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lh3/r;->f:Z

    sget-object v1, Lh3/b;->a:Lh3/b;

    iput-object v1, p0, Lh3/r;->g:Lh3/b;

    iput-boolean v0, p0, Lh3/r;->h:Z

    iput-boolean v0, p0, Lh3/r;->i:Z

    sget-object v0, Lh3/b;->b:Lh3/b;

    iput-object v0, p0, Lh3/r;->j:Lh3/b;

    sget-object v0, Lh3/b;->c:Lh3/b;

    iput-object v0, p0, Lh3/r;->k:Lh3/b;

    iput-object v1, p0, Lh3/r;->l:Lh3/b;

    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    const-string v1, "getDefault()"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, p0, Lh3/r;->m:Ljavax/net/SocketFactory;

    sget-object v0, Lh3/s;->E:Ljava/util/List;

    iput-object v0, p0, Lh3/r;->n:Ljava/util/List;

    sget-object v0, Lh3/s;->D:Ljava/util/List;

    iput-object v0, p0, Lh3/r;->o:Ljava/util/List;

    sget-object v0, Lt3/c;->a:Lt3/c;

    iput-object v0, p0, Lh3/r;->p:Lt3/c;

    sget-object v0, Lh3/f;->c:Lh3/f;

    iput-object v0, p0, Lh3/r;->q:Lh3/f;

    const/16 v0, 0x2710

    iput v0, p0, Lh3/r;->s:I

    iput v0, p0, Lh3/r;->t:I

    iput v0, p0, Lh3/r;->u:I

    return-void
.end method
