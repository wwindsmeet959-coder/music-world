.class public final LA0/e;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LA0/h;

.field public e:Ljava/lang/Object;

.field public f:LP0/i;

.field public g:I

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LA0/h;

.field public k:I


# direct methods
.method public constructor <init>(LA0/h;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LA0/e;->j:LA0/h;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LA0/e;->i:Ljava/lang/Object;

    iget p1, p0, LA0/e;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LA0/e;->k:I

    iget-object p1, p0, LA0/e;->j:LA0/h;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, LA0/h;->a(LA0/h;Landroid/view/ScrollCaptureSession;LP0/i;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
