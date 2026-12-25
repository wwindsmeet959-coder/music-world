.class public final Lh1/N;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LE2/u;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/P;

.field public g:I


# direct methods
.method public constructor <init>(Lh1/P;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/N;->f:Lh1/P;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lh1/N;->e:Ljava/lang/Object;

    iget p1, p0, Lh1/N;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/N;->g:I

    const/4 p1, 0x0

    iget-object v0, p0, Lh1/N;->f:Lh1/P;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1, p0}, Lh1/P;->i(Ljava/lang/Object;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
