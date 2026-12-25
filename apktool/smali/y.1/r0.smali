.class public final Ly/r0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ly/b0;

.field public final b:LC/X;

.field public final c:LJ0/w;

.field public final d:Z

.field public final e:Z

.field public final f:LC/g0;

.field public final g:Ly/J0;

.field public final h:Ly/I0;

.field public final i:Ly/N;

.field public final j:Ly/T;

.field public final k:LD2/c;

.field public final l:I


# direct methods
.method public constructor <init>(Ly/b0;LC/X;LJ0/w;ZZLC/g0;Ly/J0;Ly/I0;Ly/N;Ly/A;I)V
    .locals 1

    sget-object v0, Ly/X;->a:Ly/U;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/r0;->a:Ly/b0;

    iput-object p2, p0, Ly/r0;->b:LC/X;

    iput-object p3, p0, Ly/r0;->c:LJ0/w;

    iput-boolean p4, p0, Ly/r0;->d:Z

    iput-boolean p5, p0, Ly/r0;->e:Z

    iput-object p6, p0, Ly/r0;->f:LC/g0;

    iput-object p7, p0, Ly/r0;->g:Ly/J0;

    iput-object p8, p0, Ly/r0;->h:Ly/I0;

    iput-object p9, p0, Ly/r0;->i:Ly/N;

    iput-object v0, p0, Ly/r0;->j:Ly/T;

    iput-object p10, p0, Ly/r0;->k:LD2/c;

    iput p11, p0, Ly/r0;->l:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 3

    iget-object v0, p0, Ly/r0;->a:Ly/b0;

    iget-object v0, v0, Ly/b0;->d:LA/A;

    invoke-static {p1}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    new-instance v1, LJ0/k;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {p1, v2, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    invoke-virtual {v0, p1}, LA/A;->s(Ljava/util/List;)LJ0/w;

    move-result-object p1

    iget-object v0, p0, Ly/r0;->k:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
