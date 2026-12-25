.class public final LI0/d;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LI0/e;

.field public e:Ljava/util/List;

.field public f:LI0/a;

.field public g:I

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LI0/e;

.field public k:I


# direct methods
.method public constructor <init>(LI0/e;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LI0/d;->j:LI0/e;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LI0/d;->i:Ljava/lang/Object;

    iget p1, p0, LI0/d;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LI0/d;->k:I

    iget-object p1, p0, LI0/d;->j:LI0/e;

    invoke-virtual {p1, p0}, LI0/e;->a(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
