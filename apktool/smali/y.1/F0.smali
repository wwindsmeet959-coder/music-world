.class public final Ly/F0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:Ly/F0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly/F0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Ly/F0;->e:Ly/F0;

    return-void
.end method


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 3

    new-instance v0, LP0/h;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LP0/h;-><init>(J)V

    return-object v0
.end method
