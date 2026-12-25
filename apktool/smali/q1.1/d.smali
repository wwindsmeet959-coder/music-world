.class public final Lq1/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:Lq1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lq1/d;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lq1/d;->e:Lq1/d;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "CompositionLocal LocalLifecycleOwner not present"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
