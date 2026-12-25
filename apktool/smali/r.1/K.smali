.class public final Lr/K;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lr/n0;

.field public e:Lr/t;

.field public f:Ls/b;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lr/n0;

.field public i:I


# direct methods
.method public constructor <init>(Lr/n0;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lr/K;->h:Lr/n0;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lr/K;->g:Ljava/lang/Object;

    iget p1, p0, Lr/K;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lr/K;->i:I

    iget-object p1, p0, Lr/K;->h:Lr/n0;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lr/n0;->M0(Lr/n0;Lr/t;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
