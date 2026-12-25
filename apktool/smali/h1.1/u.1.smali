.class public final Lh1/u;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Lh1/P;

.field public f:LQ2/n;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lh1/P;

.field public i:I


# direct methods
.method public constructor <init>(Lh1/P;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/u;->h:Lh1/P;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/u;->g:Ljava/lang/Object;

    iget p1, p0, Lh1/u;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/u;->i:I

    iget-object p1, p0, Lh1/u;->h:Lh1/P;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lh1/P;->c(Lh1/P;Lh1/S;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
